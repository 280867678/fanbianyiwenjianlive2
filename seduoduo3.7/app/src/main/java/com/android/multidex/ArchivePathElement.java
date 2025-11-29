package com.android.multidex;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes.dex */
public class ArchivePathElement implements ClassPathElement {

    /* renamed from: a */
    public final ZipFile f11150a;

    /* renamed from: com.android.multidex.ArchivePathElement$1 */
    /* loaded from: classes.dex */
    public class C27981 implements Iterable<String> {
        public final /* synthetic */ ArchivePathElement this$0;

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return new Iterator<String>() { // from class: com.android.multidex.ArchivePathElement.1.1

                /* renamed from: a */
                public Enumeration<? extends ZipEntry> f11151a;

                /* renamed from: b */
                public ZipEntry f11152b = null;

                {
                    this.f11151a = C27981.this.this$0.f11150a.entries();
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    while (this.f11152b == null && this.f11151a.hasMoreElements()) {
                        this.f11152b = this.f11151a.nextElement();
                        if (this.f11152b.isDirectory()) {
                            this.f11152b = null;
                        }
                    }
                    return this.f11152b != null;
                }

                @Override // java.util.Iterator
                public void remove() {
                    throw new UnsupportedOperationException();
                }

                @Override // java.util.Iterator
                public String next() {
                    if (hasNext()) {
                        String name = this.f11152b.getName();
                        this.f11152b = null;
                        return name;
                    }
                    throw new NoSuchElementException();
                }
            };
        }
    }

    /* loaded from: classes.dex */
    static class DirectoryEntryException extends IOException {
    }
}
