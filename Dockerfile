# Use official Tomcat image with Java
FROM tomcat:9.0-jdk17

# Remove default Tomcat apps
RUN rm -rf /usr/local/tomcat/webapps/*

# Allow passing WAR file location via build argument (default: dist/amb1.war)
ARG WAR_FILE=dist/amb1.war

# Copy WAR file to Tomcat webapps
COPY ${WAR_FILE} /usr/local/tomcat/webapps/amb1.war

# Expose Tomcat port
EXPOSE 8080

# Start Tomcat
CMD ["catalina.sh", "run"]
