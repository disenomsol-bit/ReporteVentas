package ProyectoModulo;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

/**
 * Clase GenerateInfoFiles
 * 
 * Esta clase genera archivos planos de prueba que contienen la información
 * de productos, vendedores y ventas. Estos archivos servirán como entrada
 * para la segunda fase del proyecto.
 * 
 * Archivos generados:
 * - data/products.txt → lista de productos con ID, nombre y precio.
 * - data/salesmen_info.txt → lista de vendedores con documento, nombres y apellidos.
 * - data/sales_files/salesman_<id>.txt → ventas realizadas por cada vendedor.
 * 
 * @author TuNombre
 * @version 1.0
 */

public class GenerateInfoFiles {

	
		
		

		    private static final String[] NAMES = {"Laura", "Andrés", "Julián", "Camila", "Mateo", "Sofía", "Valentina"};
		    private static final String[] LASTNAMES = {"Ruiz", "Rodríguez", "Pardo", "Tapia", "López", "Martínez", "Gómez"};
		    private static final String[] PRODUCT_NAMES = {"Rascador", "Arena", "Comida Gatos", "Juguete", "Cama", "Collar"};

		    private static final Random random = new Random();

		    public static void main(String[] args) {
		        try {
		            // Crear carpetas si no existen
		            new File("data").mkdirs();
		            new File("data/sales_files").mkdirs();

		            // Generar archivos de prueba
		            createProductsFile(5);
		            createSalesManInfoFile(3);
		            createSalesMenFile(10, "CC", 1001);
		            createSalesMenFile(8, "TI", 1002);
		            createSalesMenFile(12, "CC", 1003);

		            System.out.println("✅ Archivos generados correctamente en la carpeta /data");
		        } catch (Exception e) {
		            System.err.println("❌ Error al generar los archivos: " + e.getMessage());
		        }
		    }

		    /**
		     * Genera un archivo con información pseudoaleatoria de productos.
		     * 
		     * @param productsCount Número de productos a generar.
		     * @throws IOException si ocurre un error al escribir el archivo.
		     */
		    public static void createProductsFile(int productsCount) throws IOException {
		        try (BufferedWriter writer = new BufferedWriter(new FileWriter("data/products.txt"))) {
		            for (int i = 1; i <= productsCount; i++) {
		                String productName = PRODUCT_NAMES[random.nextInt(PRODUCT_NAMES.length)] + "_" + i;
		                int price = 1000 + random.nextInt(9000);
		                writer.write(i + ";" + productName + ";" + price);
		                writer.newLine();
		            }
		        }
		    }

		    /**
		     * Genera un archivo con información pseudoaleatoria de vendedores.
		     * 
		     * @param salesmanCount Número de vendedores a generar.
		     * @throws IOException si ocurre un error al escribir el archivo.
		     */
		    public static void createSalesManInfoFile(int salesmanCount) throws IOException {
		        try (BufferedWriter writer = new BufferedWriter(new FileWriter("data/salesmen_info.txt"))) {
		            for (int i = 1; i <= salesmanCount; i++) {
		                String name = NAMES[random.nextInt(NAMES.length)];
		                String lastname = LASTNAMES[random.nextInt(LASTNAMES.length)];
		                writer.write("CC;" + (1000 + i) + ";" + name + ";" + lastname);
		                writer.newLine();
		            }
		        }
		    }

		    /**
		     * Genera un archivo pseudoaleatorio de ventas para un vendedor.
		     * 
		     * @param randomSalesCount Número de ventas a generar.
		     * @param type Tipo de documento del vendedor.
		     * @param id Número de documento del vendedor.
		     * @throws IOException si ocurre un error al escribir el archivo.
		     */
		    public static void createSalesMenFile(int randomSalesCount, String type, long id) throws IOException {
		        File file = new File("data/sales_files/salesman_" + id + ".txt");
		        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
		            writer.write(type + ";" + id);
		            writer.newLine();

		            for (int i = 0; i < randomSalesCount; i++) {
		                int productId = 1 + random.nextInt(PRODUCT_NAMES.length);
		                int quantity = 1 + random.nextInt(5);
		                writer.write(productId + ";" + quantity + ";");
		                writer.newLine();
		            }
		        }		

		    }
}


