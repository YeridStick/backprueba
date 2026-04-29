package co.pruebas.dynamodb.util;

import software.amazon.awssdk.services.dynamodb.endpoints.internal.Value;

public final class TouristPlaceKeys {

    private TouristPlaceKeys() {}

    private static final String SITE_PREFIX = "SITE#";
    private static final String VISIT_PREFIX = "VISIT#";
    private static final String REVIEW_PREFIX = "REVIEW#";
    private static final String CATEGORY_PREFIX = "CATEGORY#";
    private static final String CATEGORY = "CATEGORY";
    private static final String METADATA = "METADATA";

    public static String sitePk(String sitioId) {
        return SITE_PREFIX + sitioId;
    }

    public static String sitePrefix() {
        return SITE_PREFIX;
    }

    public static String metadataSk() {
        return METADATA;
    }

    public static String categoryPk(String categoryId) {
        return CATEGORY_PREFIX + categoryId;
    }

    public static String category() {
        return CATEGORY;
    }

    public static String visitSk(String day) {
        return VISIT_PREFIX + day;
    }

    public static String visitDaySk(String day) {
        return "VISIT#DAY#" + day;
    }

    public static String visitMonthSk(String day) {
        return "VISIT#MONTH#" + day.substring(0, 7);
    }

    public static String visitYearSk(String day) {
        return "VISIT#YEAR#" + day.substring(0, 4);
    }

    public static String reviewSk(String reviewId) {
        return REVIEW_PREFIX + reviewId;
    }

    public static String placesPk() {
        return "PLACES";
    }

    public static String categoryPrefix() {
        return CATEGORY_PREFIX;
    }

    public static String reviewPrefix() {
        return REVIEW_PREFIX;
    }

    public static String visitPrefix() {
        return VISIT_PREFIX;
    }

}