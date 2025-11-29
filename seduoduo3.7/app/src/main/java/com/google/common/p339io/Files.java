package com.google.common.p339io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.TreeTraverser;
import com.google.common.graph.SuccessorsFunction;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@GwtIncompatible
/* renamed from: com.google.common.io.Files */
/* loaded from: classes2.dex */
public final class Files {

    /* renamed from: a */
    public static final TreeTraverser<File> f26019a = new TreeTraverser<File>() { // from class: com.google.common.io.Files.2
        public String toString() {
            return "Files.fileTreeTraverser()";
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Iterable<File> mo17259a(File file) {
            return Files.m17261b(file);
        }
    };

    /* renamed from: b */
    public static final SuccessorsFunction<File> f26020b = new SuccessorsFunction<File>() { // from class: com.google.common.io.Files.3
        /* renamed from: a */
        public Iterable<File> mo17257b(File file) {
            return Files.m17261b(file);
        }
    };

    /* renamed from: com.google.common.io.Files$1 */
    /* loaded from: classes2.dex */
    public final class C38231 implements LineProcessor<List<String>> {

        /* renamed from: a */
        public final List<String> f26021a = Lists.m18202a();
    }

    /* renamed from: com.google.common.io.Files$FileByteSink */
    /* loaded from: classes2.dex */
    private static final class FileByteSink extends ByteSink {

        /* renamed from: a */
        public final File f26022a;

        /* renamed from: b */
        public final ImmutableSet<FileWriteMode> f26023b;

        public String toString() {
            return "Files.asByteSink(" + this.f26022a + ", " + this.f26023b + ")";
        }
    }

    /* renamed from: com.google.common.io.Files$FileByteSource */
    /* loaded from: classes2.dex */
    private static final class FileByteSource extends ByteSource {

        /* renamed from: a */
        public final File f26024a;

        public String toString() {
            return "Files.asByteSource(" + this.f26024a + ")";
        }

        @Override // com.google.common.p339io.ByteSource
        /* renamed from: a */
        public FileInputStream mo17246a() throws IOException {
            return new FileInputStream(this.f26024a);
        }
    }

    /* renamed from: com.google.common.io.Files$FilePredicate */
    /* loaded from: classes2.dex */
    private enum FilePredicate implements Predicate<File> {
        IS_DIRECTORY { // from class: com.google.common.io.Files.FilePredicate.1
            /* renamed from: a */
            public boolean apply(File file) {
                return file.isDirectory();
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Files.isDirectory()";
            }
        },
        IS_FILE { // from class: com.google.common.io.Files.FilePredicate.2
            /* renamed from: a */
            public boolean apply(File file) {
                return file.isFile();
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Files.isFile()";
            }
        };

        /* synthetic */ FilePredicate(C38231 r3) {
            this();
        }
    }

    /* renamed from: b */
    public static Iterable<File> m17261b(File file) {
        File[] listFiles;
        if (!file.isDirectory() || (listFiles = file.listFiles()) == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(Arrays.asList(listFiles));
    }
}
