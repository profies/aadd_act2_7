package es.palomafp.aadd.inm.dao;

import java.util.List;

import es.palomafp.aadd.inm.vo.Reparto;

/**
*
* IRepartoDAO: Interfaz que representa las operaciones a realizar sobre Reparto
* 
* @author Isidoro Nevares Martín - IES Virgen de la Paloma
* @date 2 oct 2025
*/

public interface IRepartoDAO {
	List<Reparto> obtenerListaRepartoPeliculasNombreActorTerminaT();
}
