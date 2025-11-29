package org.jaxen.function.ext;

import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;
import org.apache.commons.cli.HelpFormatter;
import org.jaxen.Function;
import org.jaxen.Navigator;
import org.jaxen.function.StringFunction;

public abstract class LocaleFunctionSupport implements Function {
    protected Locale getLocale(Object obj, Navigator navigator) {
        if (obj instanceof Locale) {
            return (Locale) obj;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            if (!list.isEmpty()) {
                return getLocale(list.get(0), navigator);
            }
        }
        obj = StringFunction.evaluate(obj, navigator);
        if (obj != null && obj.length() > null) {
            return findLocale(obj);
        }
        return null;
    }

    protected Locale findLocale(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, HelpFormatter.DEFAULT_OPT_PREFIX);
        if (stringTokenizer.hasMoreTokens() == null) {
            return null;
        }
        str = stringTokenizer.nextToken();
        if (!stringTokenizer.hasMoreTokens()) {
            return findLocaleForLanguage(str);
        }
        String nextToken = stringTokenizer.nextToken();
        if (stringTokenizer.hasMoreTokens()) {
            return new Locale(str, nextToken, stringTokenizer.nextToken());
        }
        return new Locale(str, nextToken);
    }

    protected Locale findLocaleForLanguage(String str) {
        for (Locale locale : Locale.getAvailableLocales()) {
            if (str.equals(locale.getLanguage())) {
                String country = locale.getCountry();
                if (country == null || country.length() == 0) {
                    country = locale.getVariant();
                    if (country == null || country.length() == 0) {
                        return locale;
                    }
                }
            }
        }
        return null;
    }
}
