/*
 
 */
package ejemplos01;

/**
 *
 * @author reroes
 */
public class Ejemplo05 {

    public static void main(String[] args) {
        // 2. numero, i[0, n]
        int numero;
        // 3. potencia, i[0, n]
        int potencia;
        // 6. resultado, i[0, n]
        int resultado;
        // numero <-- 4
        numero = 4;
        // 8. potencia <-- 3
        potencia = 3;
        // 9. resultado <-- 1
        resultado = 1;

        int contador = 1;

        do {
            resultado = resultado * numero;
            contador = contador + 1;
        } while (contador <= potencia);

        System.out.printf("%d\n", resultado);
    }
}
/*
El programa calcula la potencia de un número
(numero elevado a potencia) multiplicándolo por sí mismo dentro de un ciclo 
do-while. En este caso, toma el 4, lo multiplica 3 veces guardando el acumulado
en resultado (ya que contador va de 1 hasta 3) y al terminar muestra 64 en pantalla.
*/