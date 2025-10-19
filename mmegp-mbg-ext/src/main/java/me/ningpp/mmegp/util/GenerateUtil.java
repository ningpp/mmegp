package me.ningpp.mmegp.util;

import org.mybatis.generator.api.dom.java.Field;
import org.mybatis.generator.api.dom.java.JavaVisibility;
import org.mybatis.generator.api.dom.java.Method;
import org.mybatis.generator.api.dom.java.Parameter;
import org.mybatis.generator.internal.util.JavaBeansUtil;

public final class GenerateUtil {

    private GenerateUtil() {
    }

    public static Method getGetterMethod(Field field) {
        return getGetterMethod(field, false);
    }

    public static Method getSetterMethod(Field field) {
        return getSetterMethod(field, false);
    }

    public static Method getGetterMethod(Field field, boolean withOverride) {
        Method method = new Method(JavaBeansUtil
                .getGetterMethodName(field.getName(), field.getType()));
        method.setVisibility(JavaVisibility.PUBLIC);
        method.setReturnType(field.getType());
        method.addBodyLine("return " + field.getName() + ";");
        addOverride(method, withOverride);
        return method;
    }

    public static Method getSetterMethod(Field field, boolean withOverride) {
        Method method = new Method(
                JavaBeansUtil.getSetterMethodName(field.getName()));
        method.setVisibility(JavaVisibility.PUBLIC);
        method.addParameter(new Parameter(field.getType(), field.getName()));
        method.addBodyLine(
                "this." + field.getName() + " = " + field.getName() + ";");
        addOverride(method, withOverride);
        return method;
    }

    private static void addOverride(Method method, boolean withOverride) {
        if (withOverride) {
            method.addAnnotation("@Override");
        }
    }

}
