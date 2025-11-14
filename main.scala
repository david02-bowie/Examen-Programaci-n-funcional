//Pregunta 1

def myMethod(datos: List[Double]): Double = {
  val logs = datos.map(Math.log)

  val promedioLog = logs.sum / logs.length

  val sumaCuadrados = logs
    .map(valor => {
      val diferencia = valor - promedioLog
      diferencia * diferencia
    })
    .sum

  Math.sqrt(sumaCuadrados / logs.length)
}

 // Pregunta 2
 def ajustarPrecios(precios: List[Double], regla): List[Double] =
   var nueva = List[Double]
   for (p <- precios) {
     nueva = nueva :+ regla(p)
   }

   nueva


//pregunta 3
def generadorIncrementador(incremento: Int): Int => Int = {
  def incrementador(x: Int): Int = x + incremento
  incrementador
}





