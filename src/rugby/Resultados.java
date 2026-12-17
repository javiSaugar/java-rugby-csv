package rugby;

public class Resultados {
	String equipo;
	int puntosMarcados;
	int puntosRecibidos;
	int ganador ;
	int goalAverage;
	public Resultados(String equipo, int puntosMarcados, int puntosRecibidos,int ganador,int goalAverage) {
		this.equipo = equipo;
		this.puntosMarcados = puntosMarcados;
		this.puntosRecibidos = puntosRecibidos;
		this.ganador = ganador;
		this.goalAverage = goalAverage;
	}
	public Resultados() {

	}
	public String getEquipo() {
		return equipo;
	}
	public void setEquipo(String equipo) {
		this.equipo = equipo;
	}
	public int getPuntosMarcados() {
		return puntosMarcados;
	}
	public void setPuntosMarcados(int puntosMarcados) {
		this.puntosMarcados = puntosMarcados;
	}
	public int getPuntosRecibidos() {
		return puntosRecibidos;
	}
	public void setPuntosRecibidos(int puntosRecibidos) {
		this.puntosRecibidos = puntosRecibidos;
	}
	public int getGanador() {
		return ganador;
	}
	public void setGanador(int ganador) {
		this.ganador = ganador;
	}
	public int getGoalAverage() {
		return goalAverage;
	}
	public void setGoalAverage(int goalAverage) {
		this.goalAverage = goalAverage;
	}
	
	
}
