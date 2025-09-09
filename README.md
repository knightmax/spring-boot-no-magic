
# Spring Boot No Magic

Ce projet montre comment fonctionne la partie MVC de Spring Boot sous le capot, sans utiliser les annotations Spring MVC classiques (sauf @Configuration pour la config). Ici, on reproduit le comportement de @GetMapping avec une annotation custom (@MyGetMapping), un scan dynamique et un DispatcherServlet minimaliste.

## Fonctionnement

- **@MyGetMapping** : annotation maison pour marquer une méthode comme handler d'une route GET.
- **MyHandlerMapping** : scanne les méthodes annotées et fait le lien entre route et méthode à appeler.
- **MiniDispatcherServlet** : servlet qui délègue dynamiquement à la bonne méthode selon la route.
- **HelloController** : exemple de contrôleur utilisant @MyGetMapping.

## Lancer le projet

1. Vérifiez que votre `pom.xml` est bien en place (voir plus haut).
2. Compilez et lancez avec :

   ```shell
   ./mvnw spring-boot:run
   ```
   ou
   ```shell
   mvn spring-boot:run
   ```

3. Rendez-vous sur http://localhost:8080/hello

## Structure principale

- `NoMagicApplication.java` : point d’entrée Spring Boot
- `MiniDispatcherServlet.java` : servlet minimaliste
- `MiniDispatcherConfig.java` : enregistrement du servlet
- `MyGetMapping.java` : annotation custom
- `MyHandlerMapping.java` : scan et mapping des routes
- `HelloController.java` : exemple de contrôleur
