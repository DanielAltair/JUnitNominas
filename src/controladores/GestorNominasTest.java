package controladores;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GestorNominasTest {

	@Test
	void parametrosNegativostest() {
		GestorNominas gn = new GestorNominas();
		
		assertEquals(-1, gn.calcularSalarioNeto(-10, 50, 100));
		assertEquals(-1, gn.calcularSalarioNeto(10, -50, 100));
		assertEquals(-1, gn.calcularSalarioNeto(10, 50, -100));
		assertEquals(-1, gn.calcularSalarioNeto(-10, -50, -100));
	}
	
	@Test
	void parametrosPositivos() {
		GestorNominas gn = new GestorNominas();
		
		assertEquals(3655, gn.calcularSalarioNeto(1500, 50, 40));
		assertEquals(0, gn.calcularSalarioNeto(0, 0, 0));
		assertEquals(1755.63, gn.calcularSalarioNeto(1500.70, 3, 40));
	}
	
	@Test
	void horasExtra() {
		GestorNominas gn = new GestorNominas();
		
		assertEquals(3655, gn.calcularSalarioNeto(1500, 50, 10));
		assertEquals(3400, gn.calcularSalarioNeto(1500, 50, 0));
	}
	
	@Test
	void sueldoBrutoMenos2000() {
		GestorNominas gn = new GestorNominas();
		
		assertEquals(495, gn.calcularSalarioNeto(100, 3, 10));
		assertEquals(1700, gn.calcularSalarioNeto(2000, 0, 0));
	}
	

}
