val scafi_core  = "it.unibo.scafi" %% "scafi-core"  % "1.2.0"

ThisBuild / scalaVersion := "3.10.1"
ThisBuild / organization := "com.example"

lazy val hello = (project in file("."))
  .settings(
    name := "Hello",
    libraryDependencies ++= Seq(scafi_core)
  )
