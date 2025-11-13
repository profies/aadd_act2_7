package es.palomafp.aadd.inm.dao.impl;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import es.palomafp.aadd.inm.dao.IRepartoDAO;
import es.palomafp.aadd.inm.gestor.GestorConexionJDBC;
import es.palomafp.aadd.inm.vo.Reparto;

/**
*
* RepartoDaoGeneral: Clase que representa la implementación de un Reparto
* 
* @author Isidoro Nevares Martín - IES Virgen de la Paloma
* @date 2 oct 2025
*/

public class RepartoDaoGeneral implements IRepartoDAO{

	@Override
	public List<Reparto> obtenerListaRepartoPeliculasNombreActorTerminaT() {
		List<Reparto> listaReparto=null;
		String sentenciaSQL = """
				SELECT *
				FROM T_PAIS p join T_CONTINENTE c
				on cod_continente= codigo
				WHERE identificador=107
				""";

		// try con recursos "cerrables": Connection, Statement, ResultSet
		try (Connection conexion = GestorConexionJDBC.obtenerConexionJDBC();
				Statement stm = conexion.createStatement();
				ResultSet resultado = stm.executeQuery(sentenciaSQL);) {
			listaReparto= new ArrayList<Reparto>();
			while (resultado.next()) {
				// Completar los atributos de Reparto
				Reparto reparto = new Reparto();
				
				listaReparto.add(reparto);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return listaReparto;
	}

}
