/*
 * Licensed to Julian Hyde under one or more contributor license
 * agreements.  See the NOTICE file distributed with this work for
 * additional information regarding copyright ownership. Julian Hyde
 * licenses this file to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance with the
 * License.  You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package net.hydromatic.foodmart.data.hsqldb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Foodmart data set in hsqldb format.
 */
public class FoodmartHsqldb {

    /**
     * URI of the hsqldb database.
     */
    public static final String URI = "jdbc:hsqldb:res:foodmart";

    public static final String USER = "FOODMART";

    public static final String PASSWORD = "FOODMART";

    /**
     * Consumer interface for processing table metadata.
     */
    public interface TableConsumer {

        void accept(String tableName, String... quotedColumns);
    }

    /**
     * Invokes the consumer for each table in the Foodmart schema.
     *
     * @param consumer Consumer to invoke for each table with its name and quoted
     *     column names
     */
    public static void forEachTable(TableConsumer consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the list of table names in the Foodmart schema.
     */
    public static List<String> tableNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a table name to a CSV file URI relative to the jar file root.
     *
     * <p>For example, {@code tableUri("customer")} returns {@code
     * "/csv/customer.csv"}.
     */
    public static String tableUri(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the INSERT statements for all Foodmart schema data.
     *
     * <p>Generates statements by reading from the CSV files lazily using an
     * iterator.
     *
     * @return an iterable of INSERT statements
     */
    public static Iterable<String> generateInserts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
// End FoodmartHsqldb.java
