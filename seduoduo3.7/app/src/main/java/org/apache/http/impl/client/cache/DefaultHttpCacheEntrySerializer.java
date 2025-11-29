package org.apache.http.impl.client.cache;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import org.apache.http.client.cache.HttpCacheEntry;
import org.apache.http.client.cache.HttpCacheEntrySerializationException;
import org.apache.http.client.cache.HttpCacheEntrySerializer;

/* loaded from: classes3.dex */
public class DefaultHttpCacheEntrySerializer implements HttpCacheEntrySerializer {

    /* renamed from: a */
    public static final List<Pattern> f43547a = Collections.unmodifiableList(Arrays.asList(Pattern.compile("^(\\[L)?org\\.apache\\.http\\.(.*)"), Pattern.compile("^(\\[L)?java\\.util\\.(.*)"), Pattern.compile("^(\\[L)?java\\.lang\\.(.*)$"), Pattern.compile("^\\[B$")));

    /* renamed from: b */
    public final List<Pattern> f43548b = f43547a;

    /* loaded from: classes3.dex */
    private static class RestrictedObjectInputStream extends ObjectInputStream {

        /* renamed from: a */
        public final List<Pattern> f43549a;

        /* renamed from: a */
        public final boolean m1222a(ObjectStreamClass objectStreamClass) {
            for (Pattern pattern : this.f43549a) {
                if (pattern.matcher(objectStreamClass.getName()).matches()) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.io.ObjectInputStream
        public Class<?> resolveClass(ObjectStreamClass objectStreamClass) throws IOException, ClassNotFoundException {
            if (!m1222a(objectStreamClass)) {
                return super.resolveClass(objectStreamClass);
            }
            throw new HttpCacheEntrySerializationException(String.format("Class %s is not allowed for deserialization", objectStreamClass.getName()));
        }

        public RestrictedObjectInputStream(InputStream inputStream, List<Pattern> list) throws IOException {
            super(inputStream);
            this.f43549a = list;
        }
    }

    @Override // org.apache.http.client.cache.HttpCacheEntrySerializer
    /* renamed from: a */
    public void mo1223a(HttpCacheEntry httpCacheEntry, OutputStream outputStream) throws IOException {
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(outputStream);
        try {
            objectOutputStream.writeObject(httpCacheEntry);
        } finally {
            objectOutputStream.close();
        }
    }

    @Override // org.apache.http.client.cache.HttpCacheEntrySerializer
    /* renamed from: a */
    public HttpCacheEntry mo1224a(InputStream inputStream) throws IOException {
        RestrictedObjectInputStream restrictedObjectInputStream = new RestrictedObjectInputStream(inputStream, this.f43548b);
        try {
            try {
                return (HttpCacheEntry) restrictedObjectInputStream.readObject();
            } catch (ClassNotFoundException e) {
                throw new HttpCacheEntrySerializationException("Class not found: " + e.getMessage(), e);
            }
        } finally {
            restrictedObjectInputStream.close();
        }
    }
}
