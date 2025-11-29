package p477jc.sparta;

import java.util.Hashtable;

/* renamed from: jc.sparta.Sparta */
/* loaded from: classes.dex */
public class Sparta {
    private static Internment internment_ = new Internment() { // from class: jc.sparta.Sparta.1
        private final Hashtable strings_ = new Hashtable();

        @Override // p477jc.sparta.Sparta.Internment
        public String intern(String str) {
            String str2 = (String) this.strings_.get(str);
            if (str2 != null) {
                return str2;
            }
            this.strings_.put(str, str);
            return str;
        }
    };
    private static CacheFactory cacheFactory_ = new CacheFactory() { // from class: jc.sparta.Sparta.2
        @Override // p477jc.sparta.Sparta.CacheFactory
        public Cache create() {
            return new HashtableCache();
        }
    };

    /* renamed from: jc.sparta.Sparta$Cache */
    /* loaded from: classes.dex */
    public interface Cache {
        Object get(Object obj);

        Object put(Object obj, Object obj2);

        int size();
    }

    /* renamed from: jc.sparta.Sparta$CacheFactory */
    /* loaded from: classes.dex */
    public interface CacheFactory {
        Cache create();
    }

    /* renamed from: jc.sparta.Sparta$Internment */
    /* loaded from: classes.dex */
    public interface Internment {
        String intern(String str);
    }

    public static String intern(String str) {
        return internment_.intern(str);
    }

    public static void setInternment(Internment internment) {
        internment_ = internment;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Cache newCache() {
        return cacheFactory_.create();
    }

    public static void setCacheFactory(CacheFactory cacheFactory) {
        cacheFactory_ = cacheFactory;
    }

    /* renamed from: jc.sparta.Sparta$HashtableCache */
    /* loaded from: classes.dex */
    private static class HashtableCache extends Hashtable implements Cache {
        private HashtableCache() {
        }
    }
}
