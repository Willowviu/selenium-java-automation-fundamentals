import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


import org.testng.annotations.Test;


public class Streams {

	@Test
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> values = Arrays.asList(1,6,2,7,3,6,4,5,2,6,3,7,8,4,9,4,0);
		// Pregunta de entrevista de trabajo muy comun
		// Pinta solo los numeros que no se repitan
		// Ordena la Array - y dame el 3er indice
		
		//values.stream().distinct().forEach(s->System.out.println());
		List<Integer> list = values.stream().distinct().sorted().collect(Collectors.toList());
		System.out.println(list.get(2));
		
	}

}
