package operacoes;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Aluno
 */
public class operacaoTeste {
 @Test   
public void testeSomar(){
    Operacao operacao = new Operacao();
    int resultado = operacao.somar(1,2);
    assertEquals(3, resultado);
}

   
}
