package es.palomafp.aadd.inm.dao.impl;

import es.palomafp.aadd.inm.dao.IPaisDAO;
import es.palomafp.aadd.inm.vo.Continente;
import es.palomafp.aadd.inm.vo.Pais;
import inm.mapamundi.dao.impl.PaisINMDaoJDBC;
import inm.mapamundi.inm.dao.IPaisINMDAO;

/**
 *
 * PaisDaoGeneral: Clase que representa la implementación de un Pais
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 2 oct 2025
 */

public class PaisDaoJAR implements IPaisDAO {

	@Override
	public Pais obtenerPais(int identificadorPais) {
		Pais pais = null;
		IPaisINMDAO paisINMDAO = new PaisINMDaoJDBC();
		inm.mapamundi.vo.Pais paisINM = paisINMDAO.obtenerPaisPorID(identificadorPais);
		if (paisINM != null) {
			// Información del Continente
			Continente continente = new Continente();
			continente.setCodigo(paisINM.getContinente().getCodigo());
			continente.setNombre(paisINM.getContinente().getNombre());

			// Información del País
			pais = new Pais();
			pais.setIdentificador(identificadorPais);
			pais.setNombre(paisINM.getNombre());
			pais.setCapital(paisINM.getCapital());
			
			pais.setContinente(continente);
		}
		return pais;
	}

}
