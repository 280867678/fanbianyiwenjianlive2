package org.eclipse.jetty.util.ajax;

import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import org.eclipse.jetty.util.ajax.JSON.Convertor;
import org.eclipse.jetty.util.ajax.JSON.Output;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class JSONPojoConvertor implements Convertor {
    public static final NumberType DOUBLE = new NumberType() {
        public Object getActualValue(Number number) {
            return number instanceof Double ? number : new Double(number.doubleValue());
        }
    };
    public static final NumberType FLOAT = new NumberType() {
        public Object getActualValue(Number number) {
            return new Float(number.floatValue());
        }
    };
    public static final Object[] GETTER_ARG = new Object[0];
    public static final NumberType INTEGER = new NumberType() {
        public Object getActualValue(Number number) {
            return new Integer(number.intValue());
        }
    };
    private static final Logger LOG = Log.getLogger(JSONPojoConvertor.class);
    public static final NumberType LONG = new NumberType() {
        public Object getActualValue(Number number) {
            return number instanceof Long ? number : new Long(number.longValue());
        }
    };
    public static final Object[] NULL_ARG = new Object[]{null};
    public static final NumberType SHORT = new NumberType() {
        public Object getActualValue(Number number) {
            return new Short(number.shortValue());
        }
    };
    private static final Map<Class<?>, NumberType> __numberTypes = new HashMap();
    protected Set<String> _excluded;
    protected boolean _fromJSON;
    protected Map<String, Method> _getters;
    protected Class<?> _pojoClass;
    protected Map<String, Setter> _setters;

    public interface NumberType {
        Object getActualValue(Number number);
    }

    public static class Setter {
        protected Class<?> _componentType;
        protected NumberType _numberType = ((NumberType) JSONPojoConvertor.__numberTypes.get(this._type));
        protected String _propertyName;
        protected Method _setter;
        protected Class<?> _type;

        public Setter(String str, Method method) {
            this._propertyName = str;
            this._setter = method;
            this._type = method.getParameterTypes()[null];
            if (this._numberType == null && this._type.isArray() != null) {
                this._componentType = this._type.getComponentType();
                this._numberType = (NumberType) JSONPojoConvertor.__numberTypes.get(this._componentType);
            }
        }

        public String getPropertyName() {
            return this._propertyName;
        }

        public Method getMethod() {
            return this._setter;
        }

        public NumberType getNumberType() {
            return this._numberType;
        }

        public Class<?> getType() {
            return this._type;
        }

        public Class<?> getComponentType() {
            return this._componentType;
        }

        public boolean isPropertyNumber() {
            return this._numberType != null;
        }

        public void invoke(Object obj, Object obj2) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
            if (obj2 == null) {
                this._setter.invoke(obj, JSONPojoConvertor.NULL_ARG);
            } else {
                invokeObject(obj, obj2);
            }
        }

        protected void invokeObject(Object obj, Object obj2) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
            if (!this._type.isEnum()) {
                if (this._numberType == null || !(obj2 instanceof Number)) {
                    if (!Character.TYPE.equals(this._type)) {
                        if (!Character.class.equals(this._type)) {
                            if (this._componentType == null || !obj2.getClass().isArray()) {
                                this._setter.invoke(obj, new Object[]{obj2});
                            } else if (this._numberType == null) {
                                int length = Array.getLength(obj2);
                                try {
                                    System.arraycopy(obj2, 0, Array.newInstance(this._componentType, length), 0, length);
                                    this._setter.invoke(obj, new Object[]{r3});
                                } catch (Throwable e) {
                                    JSONPojoConvertor.LOG.ignore(e);
                                    this._setter.invoke(obj, new Object[]{obj2});
                                    return;
                                }
                            } else {
                                Object[] objArr = (Object[]) obj2;
                                r3 = Array.newInstance(this._componentType, objArr.length);
                                int i = 0;
                                while (i < objArr.length) {
                                    try {
                                        Array.set(r3, i, this._numberType.getActualValue((Number) objArr[i]));
                                        i++;
                                    } catch (Throwable e2) {
                                        JSONPojoConvertor.LOG.ignore(e2);
                                        this._setter.invoke(obj, new Object[]{obj2});
                                        return;
                                    }
                                }
                                this._setter.invoke(obj, new Object[]{r3});
                            }
                        }
                    }
                    this._setter.invoke(obj, new Object[]{Character.valueOf(String.valueOf(obj2).charAt(0))});
                } else {
                    this._setter.invoke(obj, new Object[]{r0.getActualValue((Number) obj2)});
                }
            } else if (obj2 instanceof Enum) {
                this._setter.invoke(obj, new Object[]{obj2});
            } else {
                this._setter.invoke(obj, new Object[]{Enum.valueOf(this._type, obj2.toString())});
            }
        }
    }

    static {
        __numberTypes.put(Short.class, SHORT);
        __numberTypes.put(Short.TYPE, SHORT);
        __numberTypes.put(Integer.class, INTEGER);
        __numberTypes.put(Integer.TYPE, INTEGER);
        __numberTypes.put(Long.class, LONG);
        __numberTypes.put(Long.TYPE, LONG);
        __numberTypes.put(Float.class, FLOAT);
        __numberTypes.put(Float.TYPE, FLOAT);
        __numberTypes.put(Double.class, DOUBLE);
        __numberTypes.put(Double.TYPE, DOUBLE);
    }

    public static NumberType getNumberType(Class<?> cls) {
        return (NumberType) __numberTypes.get(cls);
    }

    public JSONPojoConvertor(Class<?> cls) {
        this(cls, null, true);
    }

    public JSONPojoConvertor(Class<?> cls, String[] strArr) {
        this(cls, new HashSet(Arrays.asList(strArr)), 1);
    }

    public JSONPojoConvertor(Class<?> cls, Set<String> set) {
        this(cls, set, true);
    }

    public JSONPojoConvertor(Class<?> cls, Set<String> set, boolean z) {
        this._getters = new HashMap();
        this._setters = new HashMap();
        this._pojoClass = cls;
        this._excluded = set;
        this._fromJSON = z;
        init();
    }

    public JSONPojoConvertor(Class<?> cls, boolean z) {
        this(cls, null, z);
    }

    protected void init() {
        Method[] methods = this._pojoClass.getMethods();
        for (Method method : methods) {
            if (!(Modifier.isStatic(method.getModifiers()) || method.getDeclaringClass() == Object.class)) {
                String name = method.getName();
                int length = method.getParameterTypes().length;
                StringBuilder stringBuilder;
                if (length != 0) {
                    if (length == 1) {
                        if (name.startsWith("set") && name.length() > 3) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append(name.substring(3, 4).toLowerCase(Locale.ENGLISH));
                            stringBuilder.append(name.substring(4));
                            name = stringBuilder.toString();
                            if (includeField(name, method)) {
                                addSetter(name, method);
                            }
                        }
                    }
                } else if (method.getReturnType() != null) {
                    if (name.startsWith("is") && name.length() > 2) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(name.substring(2, 3).toLowerCase(Locale.ENGLISH));
                        stringBuilder.append(name.substring(3));
                        name = stringBuilder.toString();
                    } else if (name.startsWith("get") && name.length() > 3) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(name.substring(3, 4).toLowerCase(Locale.ENGLISH));
                        stringBuilder.append(name.substring(4));
                        name = stringBuilder.toString();
                    }
                    if (includeField(name, method)) {
                        addGetter(name, method);
                    }
                }
            }
        }
    }

    protected void addGetter(String str, Method method) {
        this._getters.put(str, method);
    }

    protected void addSetter(String str, Method method) {
        this._setters.put(str, new Setter(str, method));
    }

    protected Setter getSetter(String str) {
        return (Setter) this._setters.get(str);
    }

    protected boolean includeField(String str, Method method) {
        method = this._excluded;
        if (method != null) {
            if (method.contains(str) != null) {
                return null;
            }
        }
        return true;
    }

    protected int getExcludedCount() {
        Set set = this._excluded;
        return set == null ? 0 : set.size();
    }

    public Object fromJSON(Map map) {
        try {
            Object newInstance = this._pojoClass.newInstance();
            setProps(newInstance, map);
            return newInstance;
        } catch (Map map2) {
            throw new RuntimeException(map2);
        }
    }

    public int setProps(Object obj, Map<?, ?> map) {
        map = map.entrySet().iterator();
        int i = 0;
        while (map.hasNext()) {
            Entry entry = (Entry) map.next();
            Setter setter = getSetter((String) entry.getKey());
            if (setter != null) {
                try {
                    setter.invoke(obj, entry.getValue());
                    i++;
                } catch (Throwable e) {
                    Logger logger = LOG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this._pojoClass.getName());
                    stringBuilder.append("#");
                    stringBuilder.append(setter.getPropertyName());
                    stringBuilder.append(" not set from ");
                    stringBuilder.append(entry.getValue().getClass().getName());
                    stringBuilder.append("=");
                    stringBuilder.append(entry.getValue().toString());
                    logger.warn(stringBuilder.toString(), new Object[0]);
                    log(e);
                }
            }
        }
        return i;
    }

    public void toJSON(Object obj, Output output) {
        if (this._fromJSON) {
            output.addClass(this._pojoClass);
        }
        for (Entry entry : this._getters.entrySet()) {
            try {
                output.add((String) entry.getKey(), ((Method) entry.getValue()).invoke(obj, GETTER_ARG));
            } catch (Throwable e) {
                LOG.warn("{} property '{}' excluded. (errors)", new Object[]{this._pojoClass.getName(), entry.getKey()});
                log(e);
            }
        }
    }

    protected void log(Throwable th) {
        LOG.ignore(th);
    }
}
