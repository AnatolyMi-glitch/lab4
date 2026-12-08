package com.university.hr.domain.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

public class VacationRequest extends Entity<UUID> {
    public enum Status { PENDING, APPROVED, REJECTED }

    private final LocalDate startDate;
    private final LocalDate endDate;
    private Status status;

    public VacationRequest(UUID id, LocalDate startDate, LocalDate endDate) {
        super(id);
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Vacation dates cannot be null");

rm -rf src pom.xml

mkdir -p src/main/java/com/university/library/{domain/{model,service,event,repository},application/{service,dto},infrastructure/{persistence,integration},interfaces/rest} src/test/java/com/university/library/domain/model && cat << 'EOF' > pom.xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://apache.org" xmlns:xsi="http://w3.org" xsi:schemaLocation="http://apache.org http://apache.org">
    <modelVersion>4.0.0</modelVersion>
    <groupId>com.university</groupId>
    <artifactId>library-domain</artifactId>
    <version>1.0-SNAPSHOT</version>
    <properties>
        <maven.compiler.source>17</maven.compiler.source>
        <maven.compiler.target>17</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>
    <dependencies>
        <dependency><groupId>org.junit.jupiter</groupId><artifactId>junit-jupiter</artifactId><version>5.10.2</version><scope>test</scope></dependency>
        <dependency><groupId>org.assertj</groupId><artifactId>assertj-core</artifactId><version>3.25.3</version><scope>test</scope></dependency>
    </dependencies>
</project>
