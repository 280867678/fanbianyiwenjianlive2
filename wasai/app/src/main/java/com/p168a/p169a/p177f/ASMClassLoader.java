package com.p168a.p169a.p177f;

import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONArray;
import com.p168a.p169a.JSONAware;
import com.p168a.p169a.JSONException;
import com.p168a.p169a.JSONObject;
import com.p168a.p169a.JSONPath;
import com.p168a.p169a.JSONPathException;
import com.p168a.p169a.JSONReader;
import com.p168a.p169a.JSONStreamAware;
import com.p168a.p169a.JSONWriter;
import com.p168a.p169a.TypeReference;
import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p172c.Feature;
import com.p168a.p169a.p172c.JSONLexer;
import com.p168a.p169a.p172c.JSONLexerBase;
import com.p168a.p169a.p172c.JSONReaderScanner;
import com.p168a.p169a.p172c.JSONScanner;
import com.p168a.p169a.p172c.JSONToken;
import com.p168a.p169a.p172c.ParseContext;
import com.p168a.p169a.p172c.ParserConfig;
import com.p168a.p169a.p172c.SymbolTable;
import com.p168a.p169a.p172c.p173a.AutowiredObjectDeserializer;
import com.p168a.p169a.p172c.p173a.DefaultFieldDeserializer;
import com.p168a.p169a.p172c.p173a.ExtraProcessable;
import com.p168a.p169a.p172c.p173a.ExtraProcessor;
import com.p168a.p169a.p172c.p173a.ExtraTypeProvider;
import com.p168a.p169a.p172c.p173a.FieldDeserializer;
import com.p168a.p169a.p172c.p173a.JavaBeanDeserializer;
import com.p168a.p169a.p172c.p173a.ObjectDeserializer;
import com.p168a.p169a.p174d.AfterFilter;
import com.p168a.p169a.p174d.BeanContext;
import com.p168a.p169a.p174d.BeforeFilter;
import com.p168a.p169a.p174d.ContextObjectSerializer;
import com.p168a.p169a.p174d.ContextValueFilter;
import com.p168a.p169a.p174d.JSONSerializer;
import com.p168a.p169a.p174d.JavaBeanSerializer;
import com.p168a.p169a.p174d.LabelFilter;
import com.p168a.p169a.p174d.Labels;
import com.p168a.p169a.p174d.NameFilter;
import com.p168a.p169a.p174d.ObjectSerializer;
import com.p168a.p169a.p174d.PropertyFilter;
import com.p168a.p169a.p174d.PropertyPreFilter;
import com.p168a.p169a.p174d.SerialContext;
import com.p168a.p169a.p174d.SerializeBeanInfo;
import com.p168a.p169a.p174d.SerializeConfig;
import com.p168a.p169a.p174d.SerializeFilter;
import com.p168a.p169a.p174d.SerializeFilterable;
import com.p168a.p169a.p174d.SerializeWriter;
import com.p168a.p169a.p174d.SerializerFeature;
import com.p168a.p169a.p174d.ValueFilter;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.ProtectionDomain;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.a.a.f.a */
/* loaded from: classes.dex */
public class ASMClassLoader extends ClassLoader {

    /* renamed from: b */
    private static Map<String, Class<?>> f7794b = new HashMap();

    /* renamed from: a */
    private static ProtectionDomain f7793a = (ProtectionDomain) AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: com.a.a.f.a.1
        @Override // java.security.PrivilegedAction
        public Object run() {
            return ASMClassLoader.class.getProtectionDomain();
        }
    });

    static {
        Class<?>[] clsArr;
        for (Class<?> cls : new Class[]{JSON.class, JSONObject.class, JSONArray.class, JSONPath.class, JSONAware.class, JSONException.class, JSONPathException.class, JSONReader.class, JSONStreamAware.class, JSONWriter.class, TypeReference.class, FieldInfo.class, TypeUtils.class, IOUtils.class, IdentityHashMap.class, ParameterizedTypeImpl.class, JavaBeanInfo.class, ObjectSerializer.class, JavaBeanSerializer.class, SerializeFilterable.class, SerializeBeanInfo.class, JSONSerializer.class, SerializeWriter.class, SerializeFilter.class, Labels.class, LabelFilter.class, ContextValueFilter.class, AfterFilter.class, BeforeFilter.class, NameFilter.class, PropertyFilter.class, PropertyPreFilter.class, ValueFilter.class, SerializerFeature.class, ContextObjectSerializer.class, SerialContext.class, SerializeConfig.class, JavaBeanDeserializer.class, ParserConfig.class, DefaultJSONParser.class, JSONLexer.class, JSONLexerBase.class, ParseContext.class, JSONToken.class, SymbolTable.class, Feature.class, JSONScanner.class, JSONReaderScanner.class, AutowiredObjectDeserializer.class, ObjectDeserializer.class, ExtraProcessor.class, ExtraProcessable.class, ExtraTypeProvider.class, BeanContext.class, FieldDeserializer.class, DefaultFieldDeserializer.class}) {
            f7794b.put(cls.getName(), cls);
        }
    }

    public ASMClassLoader() {
        super(m16955a());
    }

    public ASMClassLoader(ClassLoader classLoader) {
        super(classLoader);
    }

    /* renamed from: a */
    static ClassLoader m16955a() {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader != null) {
            try {
                contextClassLoader.loadClass(JSON.class.getName());
                return contextClassLoader;
            } catch (ClassNotFoundException unused) {
            }
        }
        return JSON.class.getClassLoader();
    }

    @Override // java.lang.ClassLoader
    protected Class<?> loadClass(String str, boolean z) throws ClassNotFoundException {
        Class<?> cls = f7794b.get(str);
        if (cls != null) {
            return cls;
        }
        try {
            return super.loadClass(str, z);
        } catch (ClassNotFoundException e) {
            throw e;
        }
    }

    /* renamed from: a */
    public Class<?> m16953a(String str, byte[] bArr, int i, int i2) throws ClassFormatError {
        return defineClass(str, bArr, i, i2, f7793a);
    }

    /* renamed from: a */
    public boolean m16954a(Class<?> cls) {
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader == null) {
            return false;
        }
        for (ClassLoader classLoader2 = this; classLoader2 != null; classLoader2 = classLoader2.getParent()) {
            if (classLoader2 == classLoader) {
                return false;
            }
        }
        return true;
    }
}
