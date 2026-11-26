/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lanchonete;

import view.Tela; // 'Tela' com T maiúsculo
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.UIManager;


/**
 * @author caiomarty
 */
public class Lanches {
    public static void main(String[] args) {
        // Ativa o tema moderno FlatLaf
        FlatLightLaf.setup();
        
        // Customizações visuais
        UIManager.put("Button.arc", 999);
        UIManager.put("Component.arc", 12);
        UIManager.put("TextComponent.arc", 12);
        
        // Instancia e abre a tela corretamente com T maiúsculo
        Tela telaLanches = new Tela();
        telaLanches.setVisible(true);
    }
}
