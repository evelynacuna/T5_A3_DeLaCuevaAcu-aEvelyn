import java.util.Arrays;
import java.util.Random;


class OrdenamientoExterno{
	static long recorridos1 = 0;
	static long comparaciones1 = 0;
	static long intercambios1 = 0;
	
	//----- METODO DE INTERCALACION -------
	static int recorridos2 = 0;
	static int comparaciones2 = 0;
	static int intercambios2 = 0;
	
	public static int[] intercalar(int [] listaA, int[]listaB) {
		
		int [] resultado = new int[listaA.length + listaB.length];
		
		int i=0, j=0, k=0;
		
		while(i<listaA.length && j< listaB.length) {
			recorridos2++;
			comparaciones2++;
			if(listaA[i]<=listaB[j]) {
				resultado [k++] = listaA[i++];
			}else {
				resultado[k++]= listaB[j++];
			}
			intercambios2++;
		}
		
		while (i<listaA.length) {
			recorridos2++;
			resultado[k++] = listaA[i++];
			intercambios2++;
		}
		while(j<listaB.length) {
			recorridos2++;
			resultado[k++] = listaB[j++];
			intercambios2++;
		}
		
		return resultado;
	}
	
	public static void resultados2() {
		System.out.println("Recorridos: " + recorridos2);
		System.out.println("Comparaciones: " + comparaciones2);
		System.out.println("Intercambios: " + intercambios2 );
		recorridos2=0;
		comparaciones2 = 0;
		intercambios2 = 0;
		
		
	}
	
	
	
	public static int[] ordenarMezclaDirecta(int[]numeros) {
		//Caso base 
		if(numeros.length <= 1){
			return numeros;
		}
		
		int mitad = numeros.length/2;
		int [] izquierda = Arrays.copyOfRange(numeros, 0, mitad);
		int [] derecho = Arrays.copyOfRange(numeros, mitad, numeros.length);
		
		//Ordenar vectores Auxiliares
		
		int[] izquierdaOrdenado = ordenarMezclaDirecta(izquierda);
		int[]derechaOrdenado = ordenarMezclaDirecta(derecho);
		
		//Retorno de vectores ordenados 
		
		return mezclaDirecta(izquierdaOrdenado, derechaOrdenado);
	}
	
	private static int[] mezclaDirecta(int[]izquierda, int[]derecha) {
		
		int[]resultado = new int [izquierda.length + derecha.length];
		
		int izq = 0, der = 0, res= 0;
		
		while(izq<izquierda.length && der < derecha.length) {
			recorridos1++;
			comparaciones1++;
			if(izquierda[izq]< derecha[der]) {
				resultado[res++] = izquierda[izq++];
				
			}else {
				resultado[res++] = derecha[der++];
			}
			intercambios1++;
		}
		while(der<derecha.length) {
			recorridos1++;
			resultado[res++] = derecha[der++];
			intercambios1++;
		}
		
		while(izq < izquierda.length) {
			recorridos1++;
			resultado[res++] = izquierda[izq++];
			intercambios1++;
		}
		
		return resultado;
	}
	
	public static void resultados() {
		System.out.println("Recorridos: " + recorridos1);
		System.out.println("Comparaciones: " + comparaciones1);
		System.out.println("Intercambios: " + intercambios1);
	}
	
	
	static long recorridos = 0;
	static long comparaciones = 0;
	static long intercambios = 0;
		
	
	public void ordenarMezclaNatural (int [] datos) {
		while (!estaOrdenado(datos)) {
			recorridos++;
			
			int inicio1 = 0;
			
			while(inicio1 < datos.length-1) {
				int fin1 = encontrarFinSecuencia(datos, inicio1);
				
				if(fin1 == datos.length-1) {
					break;
				}
				int inicio2 = fin1 + 1;
				int fin2 = encontrarFinSecuencia(datos, inicio2);
				
				mezclar(datos,inicio1,fin1,inicio2,fin2);
				
				inicio1 = fin2 + 1;
			}
		}
	}
	
	private int encontrarFinSecuencia(int[] datos, int inicio) {
		while (inicio < datos.length -1) {
			comparaciones++;
			
			if(datos[inicio]<= datos[inicio+1]) {
				inicio++;
			}else {
				break;
			}
			
		}
		return inicio;
	}
	
	private void mezclar(int[] datos, int inicio1, int fin1, int inicio2, int fin2) {
		 int [] aux = new int[fin2 - inicio1 + 1];
		 
		 int i = inicio1;
		 int j = inicio2;
		 int k = 0;
		 
		 while (i<= fin1 && j<= fin2) {
			 comparaciones++;
			 
			 if(datos[i]<= datos[j]) {
				 aux[k++] = datos[i++];
			 }else {
				 aux[k++] = datos[j++];
				 
			 }
		 }
		 
		 while(i<= fin1) {
			 aux[k++] = datos[i++];
		 }
		 while (j<= fin2) {
			 aux[k++] = datos[j++];
		 }
		 
		 for(int x = 0; x< aux.length; x++) {
			 datos[inicio1 + x] = aux[x];
			 intercambios++;
		 }
		 
	}
	
	private boolean estaOrdenado(int[] datos) {
		for (int i=0; i< datos.length - 1;i++ ) {
			comparaciones++;
			
			if(datos[i] > datos[i+1]) {
				return false;
			}
		}
		return true;
	}
	public static void resulta2() {
		System.out.println("Recorridos: " + recorridos);
		System.out.println("Comparaciones: " + comparaciones);
		System.out.println("Intercambios: " + intercambios);
	}
	
}
public class PruebaOrdenamientoExterno {

	public static void main(String[] args) {
		
		int[] datosA = {1,2,4,6};
		int[]datosB = {3,5};
		long tInicio, tFin;
	//----------------------------------------------------------------------
		Random rm = new Random();
		int arrRandom[] = new int [1000];
		int arrRandom2[] = new int [10000];
		int arrRandom3[] = new int [100000];
		int arrRandom4 [] = new int [1000000];
		
		//For de 1000 datos
		for(int i=0; i<arrRandom.length; i++) {
			int n = rm.nextInt(1000);
			arrRandom[i]+= n;
		}
		
		//For de 10000 datos 
		for (int i=0; i<arrRandom2.length; i++) {
			int n = rm.nextInt(1000);
			arrRandom2[i] += n;
		}
		
		//For de 100000 datos 
		for (int i = 0; i<arrRandom3.length; i++) {
			int n = rm.nextInt(1000);
			arrRandom3[i] += n;
		}
		
		//For de 1000000 datos 
		for (int i = 0; i<arrRandom4.length; i++) {
			int n = rm.nextInt(1000);
			arrRandom4[i] += n;
		}
		//----------------------------------------------------------------------
		
		//For de 1000 datos 
		int []arr1A = new int[500];
		int []arr1B = new int[500];
		for(int i =1; i<arr1A.length; i++) {
			 int n = rm.nextInt(1000);
			 arr1A[i] += n;
		}
		Arrays.sort(arr1A);
		for(int i = 1; i<arr1B.length; i++) {
			int n = rm.nextInt(1000);
			arr1B[i] += n;
			
		}
		Arrays.sort(arr1B);
		
		//For de 10000 datos
		int []arr2A = new int[5000];
		int []arr2B = new int[5000];
		for(int i =1; i<arr2A.length; i++) {
			 int n = rm.nextInt(1000);
			 arr2A[i] += n;
		}
		Arrays.sort(arr2A);
		for(int i = 1; i<arr2B.length; i++) {
			int n = rm.nextInt(1000);
			arr2B[i] += n;
			
		}
		Arrays.sort(arr2B);
		
		//For de 100000 datos
		int []arr3A = new int[50000];
		int []arr3B = new int[50000];
		for(int i =1; i<arr3A.length; i++) {
			 int n = rm.nextInt(1000);
			 arr3A[i] += n;
		}
		Arrays.sort(arr3A);
		for(int i = 1; i<arr3B.length; i++) {
			int n = rm.nextInt(1000);
			arr3B[i] += n;
			
		}
		Arrays.sort(arr3B);
		
		//For de 1000000 datos
		int []arr4A = new int[500000];
		int []arr4B = new int[500000];
		for(int i =1; i<arr4A.length; i++) {
			 int n = rm.nextInt(1000);
			 arr4A[i] += n;
		}
		Arrays.sort(arr4A);
		for(int i = 1; i<arr4B.length; i++) {
			int n = rm.nextInt(1000);
			arr4B[i] += n;
			
		}
		Arrays.sort(arr4B);
	
		
		//-----------------------------------------------------------------------
		
		System.out.println("------------ INTERCALACION -----------------");
		System.out.println("========= 1,000 DATOS =========");
		tInicio = System.nanoTime();
		int [] listaOrdenada = OrdenamientoExterno.intercalar(arr1A, arr1B);
		tFin = System.nanoTime();
		System.out.println("Tiempo de ejecucion: " + (tFin - tInicio) + " Nanosegundos");
		OrdenamientoExterno.resultados2();
		
		System.out.println("\n========= 10,000 DATOS =========");
		tInicio = System.nanoTime();
		int[] listaOrdenada2 = OrdenamientoExterno.intercalar(arr2A, arr2B);
		tFin = System.nanoTime();
		System.out.println("Tiempo de ejecucion: " + (tFin - tInicio) + " Nanosegundos");
		OrdenamientoExterno.resultados2();
		
		System.out.println("\n========= 100,000 DATOS =========");
		tInicio = System.nanoTime();
		int[] listaOrdenada3 = OrdenamientoExterno.intercalar(arr3A, arr3B);
		tFin = System.nanoTime();
		System.out.println("Tiempo de ejecucion: " + (tFin - tInicio) + " Nanosegundos");
		OrdenamientoExterno.resultados2();
		
		System.out.println("\n========= 1,000,000 DATOS =========");
		tInicio = System.nanoTime();
		int[] listaOrdenada4 = OrdenamientoExterno.intercalar(arr4A, arr4B);
		tFin = System.nanoTime();
		System.out.println("Tiempo de ejecucion: " + (tFin - tInicio) + " Nanosegundos");
		OrdenamientoExterno.resultados2();
		
		
		
		
		
		System.out.println("\n--------- MEZCLA DIRECTA -----------");
		System.out.println("========= 1,000 DATOS =========");
		
		tInicio = System.nanoTime();
		int[] ordenado = OrdenamientoExterno.ordenarMezclaDirecta(arrRandom);
		tFin = System.nanoTime();
		System.out.println("Tiempo de ejecucion: " + (tFin - tInicio));
		OrdenamientoExterno.resultados();
		
		System.out.println("\n========= 10,000 DATOS =========");
		tInicio = System.nanoTime();
		ordenado = OrdenamientoExterno.ordenarMezclaDirecta(arrRandom2);
		tFin = System.nanoTime();
		System.out.println("Tiempo de ejecucion: " + (tFin - tInicio) + " Nanosegundos");
		OrdenamientoExterno.resultados();
		
		System.out.println("\n========= 100,000 DATOS =========");
		tInicio = System.nanoTime();
		ordenado = OrdenamientoExterno.ordenarMezclaDirecta(arrRandom3);
		tFin = System.nanoTime();
		System.out.println("Tiempo de ejecucion: " + (tFin - tInicio) + " Nanosegundos");
		OrdenamientoExterno.resultados();
		
		System.out.println("\n========= 1,000,000 DATOS =========");
		tInicio = System.nanoTime();
		ordenado = OrdenamientoExterno.ordenarMezclaDirecta(arrRandom4);
		tFin = System.nanoTime();
		System.out.println("Tiempo de ejecucion: " + (tFin - tInicio) + " Nanosegundos" );
		OrdenamientoExterno.resultados();
		
		System.out.println("\n-------------- MEZCLA NATURAL -------------");
		OrdenamientoExterno oe = new OrdenamientoExterno();
		System.out.println("========= 1,000 DATOS =========");
		tInicio = System.nanoTime();
		oe.ordenarMezclaNatural(arrRandom);
		tFin = System.nanoTime();
		System.out.println("Tiempo de ejecucion: " + (tFin - tInicio) + " Nanosegundos");
		OrdenamientoExterno.resulta2();
		
		System.out.println("\n========= 10,000 DATOS =========");
		tInicio = System.nanoTime();
		oe.ordenarMezclaNatural(arrRandom2);
		tFin = System.nanoTime();
		System.out.println("Tiempo de ejecucion: " + (tFin - tInicio) + " Nanosegundos");
		OrdenamientoExterno.resulta2();
		
		System.out.println("\n========= 100,000 DATOS =========");
		tInicio = System.nanoTime();
		oe.ordenarMezclaNatural(arrRandom3);
		tFin = System.nanoTime();
		System.out.println("Tiempo de ejecucion: " + (tFin - tInicio) + " Nanosegundos");
		OrdenamientoExterno.resulta2();
		
		System.out.println("\n========= 1,000,000 DATOS =========");
		tInicio = System.nanoTime();
		oe.ordenarMezclaNatural(arrRandom4);
		tFin = System.nanoTime();
		System.out.println("Tiempo de ejecucion: " + (tFin - tInicio) + " Nanosegundos");
		OrdenamientoExterno.resulta2();
	}
	

}
