package es.palomafp.aadd.inm;

import java.util.List;

import es.palomafp.aadd.inm.dao.IRepartoDAO;
import es.palomafp.aadd.inm.dao.impl.RepartoDaoGeneral;
import es.palomafp.aadd.inm.vo.Reparto;

/**
 *
 * GestorCine: Clase que se encarga de gestionar (Continente, Pais, Actor, Director, Pelicula, Reparto)
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 2 oct 2025
 */
public class GestorCine {
	public static void main(String[] args) {
		GestorCine gc  = new GestorCine();
		gc.imprimirRepartoPeliculasActorTerminaEnT();
	}

	private void imprimirRepartoPeliculasActorTerminaEnT() {
		IRepartoDAO iRepartoDAO = new RepartoDaoGeneral();
		List<Reparto> listaReparto = iRepartoDAO.obtenerListaRepartoPeliculasNombreActorTerminaT();
		for (Reparto reparto : listaReparto) {
			System.out.println(reparto);	
		}
	}
}
