
package gleydher.prueba;

import javax.swing.JOptionPane;

public class Prueba {
    public static void main(String[] args) {
        // Solicitar los valores con JOptionPane
        int a = Integer.parseInt(JOptionPane.showInputDialog("Introduce el valor de a:"));
        int b = Integer.parseInt(JOptionPane.showInputDialog("Introduce el valor de b:"));
        int c = Integer.parseInt(JOptionPane.showInputDialog("Introduce el valor de c:"));
        int d = Integer.parseInt(JOptionPane.showInputDialog("Introduce el valor de d:"));
        int e = Integer.parseInt(JOptionPane.showInputDialog("Introduce el valor de e:"));
        
        boolean condition = true; // puedes cambiar esto si deseas pedirlo también

        // Guardar el resultado en una cadena para mostrarlo todo junto al final
        StringBuilder resultado = new StringBuilder();
        resultado.append("Valor de a inicial = ").append(a).append("\n");

        // operador de pre-incremento
        c = ++a;
        resultado.append("Valor de c preincremento (++a) = ").append(c).append("\n");

        // operador de post-incremento
        c = b++;
        resultado.append("Valor de c postincremento (b++) = ").append(c).append("\n");

        // operador de pre-decremento
        c = --d;
        resultado.append("Valor de c predecremento (--d) = ").append(c).append("\n");

        // operador de post-decremento
        c = e--;
        resultado.append("Valor de c postdecremento (e--) = ").append(c).append("\n");

        // operador lógico NOT
        resultado.append("Valor de !condition = ").append(!condition).append("\n");

        // mostrar los valores finales
        resultado.append("\n--- Valores finales ---\n");
        resultado.append("a = ").append(a).append("\n");
        resultado.append("b = ").append(b).append("\n");
        resultado.append("c = ").append(c).append("\n");
        resultado.append("d = ").append(d).append("\n");
        resultado.append("e = ").append(e).append("\n");

        // Mostrar todos los resultados en un cuadro de diálogo
        JOptionPane.showMessageDialog(null, resultado.toString(), "Resultados", JOptionPane.INFORMATION_MESSAGE);
    }
}
