import org.apache.spark.SparkConf
import org.apache.spark.sql.expressions.Window
import org.apache.spark.sql.{DataFrame, SaveMode, SparkSession, functions}
import org.apache.spark.sql.functions.{add_months, avg, broadcast, ceil, coalesce, col, column, current_date, date_add, date_format, date_sub, datediff, dayofmonth, dense_rank, desc, floor, initcap, instr, lag, lead, length, lit, month, rand, randn, rank, regexp_extract, round, row_number, split, sum, to_date, to_timestamp, translate, when, year}
import org.apache.spark.sql.types.{IntegerType, StringType, StructField, StructType}

import java.io.FileNotFoundException

object first {
  def main(args: Array[String]): Unit = {


    val sparkconf = new SparkConf()
    sparkconf.set("spark.app.name", "spark-program")
    sparkconf.set("spark.master", "local[*]")

    val spark = SparkSession.builder()
      .config(sparkconf)
      .getOrCreate()


    import spark.implicits._

    //    val df1 = List(
    //      (1, "Karthik", "hyd"),
    //      (2, "Ravi", "mum"),
    //      (3, "meera", "che"),
    //      (4, "mohan", "bng")
    //    ).toDF("id", "name", "city")


    import spark.implicits._

    val df1 = List(
      (1, "Karthik", "karthik@gmail.com"),
      (2, "Ravi", "vinay@gmial.com")

    ).toDF("id", "name", "email")



    //val res=
      df1.select(regexp_extract(col("email"),"\\.([a-z]+)",1)).show()



  }
}
