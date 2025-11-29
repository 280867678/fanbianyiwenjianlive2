package com.google.common.reflect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Predicate;
import com.google.common.base.Splitter;
import com.google.common.collect.MultimapBuilder;
import com.google.common.collect.SetMultimap;
import com.google.common.collect.Sets;
import java.io.File;
import java.util.Set;
import java.util.logging.Logger;

@Beta
/* loaded from: classes2.dex */
public final class ClassPath {

    /* renamed from: a */
    public static final Logger f26317a = Logger.getLogger(ClassPath.class.getName());

    /* renamed from: b */
    public static final Predicate<ClassInfo> f26318b = new Predicate<ClassInfo>() { // from class: com.google.common.reflect.ClassPath.1
        /* renamed from: a */
        public boolean apply(ClassInfo classInfo) {
            return classInfo.f26320c.indexOf(36) == -1;
        }
    };

    /* renamed from: c */
    public static final Splitter f26319c = Splitter.m18983a(" ").m18991a();

    @Beta
    /* loaded from: classes2.dex */
    public static final class ClassInfo extends ResourceInfo {

        /* renamed from: c */
        public final String f26320c;

        @Override // com.google.common.reflect.ClassPath.ResourceInfo
        public String toString() {
            return this.f26320c;
        }
    }

    @VisibleForTesting
    /* loaded from: classes2.dex */
    static final class DefaultScanner extends Scanner {

        /* renamed from: b */
        public final SetMultimap<ClassLoader, String> f26321b = MultimapBuilder.m17957a().m17948c().mo17946c();
    }

    @Beta
    /* loaded from: classes2.dex */
    public static class ResourceInfo {

        /* renamed from: a */
        public final String f26322a;

        /* renamed from: b */
        public final ClassLoader f26323b;

        public boolean equals(Object obj) {
            if (!(obj instanceof ResourceInfo)) {
                return false;
            }
            ResourceInfo resourceInfo = (ResourceInfo) obj;
            return this.f26322a.equals(resourceInfo.f26322a) && this.f26323b == resourceInfo.f26323b;
        }

        public int hashCode() {
            return this.f26322a.hashCode();
        }

        public String toString() {
            return this.f26322a;
        }
    }

    /* loaded from: classes2.dex */
    static abstract class Scanner {

        /* renamed from: a */
        public final Set<File> f26324a = Sets.m17739b();
    }
}
