package rugby;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class ManejadorFicheros {
	
	public List<Partido> leePartidos(){
		List<Partido> partidos= new ArrayList<Partido>();
		File fichero = new  File("rugby.csv");
		try {
			BufferedReader gafa = new BufferedReader(new FileReader(fichero));
			String linea;
			String [] datos;
			while((linea=gafa.readLine())!= null) {
				datos = linea.split(";");
				if(datos.length > 6) {
					partidos.add(new Partido(datos[0],
							Integer.parseInt(datos[1]),datos[2],datos[3],datos[4],
							Integer.parseInt(datos[5]),Integer.parseInt(datos[6])));
				}else {
					partidos.add(new Partido(datos[0],
							Integer.parseInt(datos[1]),datos[2],datos[3],datos[4],
							0,0));
				}
			}
			gafa.close();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		return partidos;
	}
	
	
	
	public  void muestraPartidos() {
		List<Partido> partidos = this.leePartidos();
		for(Partido p: partidos) {
			System.out.println("\t|Fecha|\t\t|Local|\t\t\t|Visitante|\t");
			System.out.println("\t"+p.getFecha()+"\t"+p.getEquipo1()+"="+p.getPuntos1()+"\t\t"+
			p.getEquipo2()+"="+p.getPuntos2());
		}
	}
	
	public void estadiosMasMedia() {
		List<Partido> partidos = this.leePartidos();
		for(Partido p: partidos) {
			if(this.mediaEstadios()<p.getEspectadores()) {
				System.out.println("El estadio: "+p.getEstadio()+
						" tiene mas espectadores con: "+p.getEspectadores()+
						" de la media que es: "+this.mediaEstadios());
			}
		}
	}
	
	public void muestraMaximoAnotador() {
		List<Resultados> resultados = new ArrayList<>(resultados().values());
		int puntosTemporal=0;
		String equipoTemporal ="";
		for(Resultados r: resultados) {
			if(puntosTemporal < r.puntosMarcados) {
				equipoTemporal = r.equipo;
				puntosTemporal = r.puntosMarcados;
			}
		}
		System.out.println("El equipo que mas tantos a marcado es : "+equipoTemporal+"\n"
		+"con un total de "+puntosTemporal+"."
				);
	}
	
	public void muestraMaximoAnotado() {
		List<Resultados> resultados = new ArrayList<>(resultados().values());
		int puntosTemporal = 0;
		String equipoTemporal = "";
		for(Resultados r: resultados) {
			if(puntosTemporal < r.puntosRecibidos) {
				puntosTemporal = r.puntosRecibidos;
				equipoTemporal = r.equipo;
			}
		}
		System.out.println("El equipo que mas tantos a recibido es: "+equipoTemporal+"\n"+
		"con un total de "+puntosTemporal+" tantos");
	}
	
	
	public int mediaEstadios() {
		List<Partido> partidos = this.leePartidos();
		int nEspectadores=0;
		for(Partido p: partidos) {
			nEspectadores = nEspectadores+ p.getEspectadores();
		}
		return nEspectadores/partidos.size();
	}
	
	public HashMap<String, Resultados> resultados(){
		//https://stackoverflow.com/questions/48183999/what-is-the-difference-between-putifabsent-and-computeifabsent-in-java-8-map
		HashMap<String, Resultados> resultados = new HashMap<String, Resultados>();
		List<Partido> partidos = this.leePartidos();
		     
		 for (Partido p : partidos) {
		        resultados.putIfAbsent(p.getEquipo1(), new Resultados(p.getEquipo1(), 0, 0, 0, 0));
		        resultados.putIfAbsent(p.getEquipo2(), new Resultados(p.getEquipo2(), 0, 0, 0, 0));
		
		        Resultados local = resultados.get(p.getEquipo1());
		        Resultados visitante = resultados.get(p.getEquipo2());
		        local.setPuntosMarcados(local.getPuntosMarcados() + p.getPuntos1());
		        local.setPuntosRecibidos(local.getPuntosRecibidos() + p.getPuntos2());
		
		        visitante.setPuntosMarcados(visitante.getPuntosMarcados() + p.getPuntos2());
		        visitante.setPuntosRecibidos(visitante.getPuntosRecibidos() + p.getPuntos1());
		        // si gana equipo 1 
		        if (p.getPuntos1() > p.getPuntos2()) {
		            local.ganador += 3;
		         //pierde 1
		        } else if (p.getPuntos1() < p.getPuntos2()) {
		            visitante.ganador += 3;
		            //empate
		        } else {
		            local.ganador += 1;
		            visitante.ganador += 1;
		        }
		 }
    for (Resultados r : resultados.values()) {
        r.goalAverage = r.getPuntosMarcados() - r.getPuntosRecibidos();
    }

    return resultados;
	}
	
	public void mostrarClasificacion() {
	    List<Resultados> resultados = new ArrayList<>(resultados().values());
	    resultados.sort((a, b) -> {
	        int comparador = Integer.compare(b.ganador, a.ganador);
	        if (comparador == 0) {
	        	comparador = Integer.compare(b.goalAverage, a.goalAverage);
	        }
	        return comparador;
	    });
	    int contador = 1;
	    System.out.println("Clasificación:");
	    for (Resultados r : resultados) {
	        System.out.println(contador+"º "+r.getEquipo() + " Puntos: " +
	            r.ganador + " ,GoalAvegare: " +r.goalAverage);
	        contador ++;
	    }
	}



}
