

package model;
import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

/**
 * @author Cosme Teixeira da Silva - Novembro 2026 - Senac/MG
 */
public class SanduicheModel {

    // CREATE: grava um sanduíche novo no banco
    public void inserir(String nome, String ingredientes, String tamanho, double preco) {
        // os ? são "buracos" que serão preenchidos logo abaixo
        String sql = "INSERT INTO contato (nome, ingredientes, tamanho, preco) VALUES (?, ?, ?, ?)";
        try {
            // pede uma conexão aberta para a classe Conexao
            Connection con = Conexao.conectar();
            // prepara o comando SQL
            PreparedStatement ps = con.prepareStatement(sql);
            // preenche cada ? na ordem (1, 2, 3, 4) com os parâmetros recebidos
            ps.setString(1, nome);
            ps.setString(2, ingredientes);
            ps.setString(3, tamanho);
            ps.setDouble(4, preco);
            // executa o comando (INSERT, UPDATE e DELETE usam executeUpdate)
            ps.executeUpdate();
            // fecha tudo que foi aberto
            ps.close();
            con.close();
        } catch (Exception erro) {
            System.out.println("Erro ao inserir: " + erro.getMessage());
        }
    }

    // ===== R = READ: devolve todos os sanduíches (uma linha = um Object[]) =====
    public ArrayList<Object[]> listarTodos() {
        ArrayList<Object[]> linhas = new ArrayList<>();
        String sql = "SELECT id, nome, ingredientes, tamanho, preco FROM contato order by nome";

        try (Connection con = Conexao.conectar()) {
            //Executar a SQL acima
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            //montando a lista de todos registros
            while (rs.next()) {
                Object[] linha = {
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("ingredientes"),
                    rs.getString("tamanho"),
                    rs.getDouble("preco")
                };
                linhas.add(linha);
            }
            //mostrar a quantidade de registros no Terminal JAVA
            System.out.println("Quantidade de Registros no Banco: " + linhas.size());
            //retorna para quem chamou todos registros
            return linhas;

        } catch (Exception e) {
            System.out.println("Erro ao listar: " + e.getMessage());
        }
        return linhas;
    }

    // U = UPDATE: altera o sanduíche que tem o id informado
    public String atualizar(int id, String nome, String ingredientes, String tamanho, double preco) {
        String sql = "UPDATE contato SET nome = ?, ingredientes = ?, tamanho = ?, preco = ? WHERE id = ?";
        try {
            // pede uma conexão aberta para a classe Conexao
            Connection con = Conexao.conectar();
            // prepara o comando SQL
            PreparedStatement ps = con.prepareStatement(sql);
            // preenche cada ? na ordem (1, 2, 3, 4, 5)
            ps.setString(1, nome);
            ps.setString(2, ingredientes);
            ps.setString(3, tamanho);
            ps.setDouble(4, preco);
            ps.setInt(5, id); // o id vem por último, na posição do WHERE
            // executa o comando e retorna quantas linhas foram afetadas
            int linhas = ps.executeUpdate();
            ps.close();
            con.close();
            if (linhas > 0) {
                System.out.println("Atualizado Com Sucesso");
                return "Registro Atualizado com Sucesso";
            } else {
                System.out.println("Nenhum sanduíche encontrado com o id " + id);
                return "Registro não Localizado";
            }

        } catch (Exception erro) {
            System.out.println("Erro ao atualizar: " + erro.getMessage());
            return "Erro ao tentar Atualizar";
        }
    }

    // D = DELETE: apaga o sanduíche que tem o id informado
    public String excluir(int id) {
        String sql = "DELETE FROM contato WHERE id = ?";
        try {
            Connection con = Conexao.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();
            con.close();
            return "Deletado com Sucesso";

        } catch (Exception erro) {
            System.out.println("Erro ao excluir: " + erro.getMessage());
            return "Erro ao Deletar";
        }
    }

}
