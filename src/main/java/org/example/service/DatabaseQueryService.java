package org.example.service;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.example.database.Database;
import org.example.util.SqlReader;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseQueryService {

    @Data
    @AllArgsConstructor
    public static class MaxSalaryWorker {
        private String name;
        private int salary;
    }

    @Data @AllArgsConstructor
    public static class MaxProjectCountClient {
        private String name;
        private int projectCount;
    }

    @Data @AllArgsConstructor
    public static class LongestProject {
        private String name;
        private int monthCount;
    }

    @Data @AllArgsConstructor
    public static class YoungestEldestWorker {
        private String type;
        private String name;
        private String birthday;
    }

    @Data @AllArgsConstructor
    public static class ProjectPrice {
        private String name;
        private long price;
    }

    public List<MaxSalaryWorker> findMaxSalaryWorker() {
        String sql = SqlReader.readSqlFile("sql/find_max_salary_worker.sql");
        List<MaxSalaryWorker> result = new ArrayList<>();
        try (ResultSet rs = Database.getInstance().getConnection().createStatement().executeQuery(sql)) {
            while (rs.next()) {
                result.add(new MaxSalaryWorker(rs.getString("NAME"), rs.getInt("SALARY")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return result;
    }

    public List<MaxProjectCountClient> findMaxProjectsClient() {
        String sql = SqlReader.readSqlFile("sql/find_max_projects_client.sql");
        List<MaxProjectCountClient> result = new ArrayList<>();
        try (ResultSet rs = Database.getInstance().getConnection().createStatement().executeQuery(sql)) {
            while (rs.next()) {
                result.add(new MaxProjectCountClient(rs.getString("NAME"), rs.getInt("PROJECT_COUNT")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return result;
    }

    public List<LongestProject> findLongestProject() {
        String sql = SqlReader.readSqlFile("sql/find_longest_project.sql");
        List<LongestProject> result = new ArrayList<>();
        try (ResultSet rs = Database.getInstance().getConnection().createStatement().executeQuery(sql)) {
            while (rs.next()) {
                result.add(new LongestProject(rs.getString("NAME"), rs.getInt("MONTH_COUNT")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return result;
    }

    public List<YoungestEldestWorker> findYoungestEldestWorkers() {
        String sql = SqlReader.readSqlFile("sql/find_youngest_eldest_workers.sql");
        List<YoungestEldestWorker> result = new ArrayList<>();
        try (ResultSet rs = Database.getInstance().getConnection().createStatement().executeQuery(sql)) {
            while (rs.next()) {
                result.add(new YoungestEldestWorker(
                        rs.getString("TYPE"), rs.getString("NAME"), rs.getString("BIRTHDAY")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return result;
    }

    public List<ProjectPrice> printProjectPrices() {
        String sql = SqlReader.readSqlFile("sql/print_project_prices.sql");
        List<ProjectPrice> result = new ArrayList<>();
        try (ResultSet rs = Database.getInstance().getConnection().createStatement().executeQuery(sql)) {
            while (rs.next()) {
                result.add(new ProjectPrice(rs.getString("NAME"), rs.getLong("PRICE")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return result;
    }
    public static void main() {
        DatabaseQueryService queryService = new DatabaseQueryService();

        System.out.println("=== РЕЗУЛЬТАТИ ВИБІРКИ З БД ===\n");

        System.out.println("--- Max Salary Workers ---");
        List<MaxSalaryWorker> maxSalaryWorkers = queryService.findMaxSalaryWorker();
        maxSalaryWorkers.forEach(System.out::println);

        System.out.println("\n--- Max Projects Clients ---");
        List<MaxProjectCountClient> maxProjectsClients = queryService.findMaxProjectsClient();
        maxProjectsClients.forEach(System.out::println);

        System.out.println("\n--- Longest Projects (in months) ---");
        List<LongestProject> longestProjects = queryService.findLongestProject();
        longestProjects.forEach(System.out::println);

        System.out.println("\n--- Youngest and Eldest Workers ---");
        List<YoungestEldestWorker> youngestEldestWorkers = queryService.findYoungestEldestWorkers();
        youngestEldestWorkers.forEach(System.out::println);
        System.out.println("\n--- Project Prices ---");
        List<ProjectPrice> projectPrices = queryService.printProjectPrices();
        projectPrices.forEach(System.out::println);

        System.out.println("\n===============================");
    }
}