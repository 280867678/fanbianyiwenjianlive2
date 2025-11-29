package kotlin.p507io;

import com.alipay.sdk.util.C2789f;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.one.cucumber.constants.C8899c;
import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.C19198bn;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.AbstractC19231b;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19599u;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.jvm.p509a.AbstractC19529m;
import kotlin.sequences.AbstractC19710m;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u001a\u001b\u001cB\u0019\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0089\u0001\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b\u00128\u0010\f\u001a4\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014¢\u0006\u0002\u0010\u0015J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0096\u0002J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0014J\u001a\u0010\u0007\u001a\u00020\u00002\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\bJ \u0010\f\u001a\u00020\u00002\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\rJ\u001a\u0010\n\u001a\u00020\u00002\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R@\u0010\f\u001a4\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000b\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m10020e = {"Lkotlin/io/FileTreeWalk;", "Lkotlin/sequences/Sequence;", "Ljava/io/File;", C6639b.f21503L, "direction", "Lkotlin/io/FileWalkDirection;", "(Ljava/io/File;Lkotlin/io/FileWalkDirection;)V", "onEnter", "Lkotlin/Function1;", "", "onLeave", "", "onFail", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", C8899c.C8901b.f28961f, "Ljava/io/IOException;", C8899c.C8901b.f28960e, "maxDepth", "", "(Ljava/io/File;Lkotlin/io/FileWalkDirection;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;I)V", "iterator", "", "depth", "function", "DirectoryState", "FileTreeWalkIterator", "WalkState", "kotlin-stdlib"})
/* renamed from: kotlin.io.g */
/* loaded from: classes.dex */
public final class C19496g implements AbstractC19710m<File> {

    /* renamed from: a */
    private final File f60059a;

    /* renamed from: b */
    private final FileWalkDirection f60060b;

    /* renamed from: c */
    private final AbstractC19518b<File, Boolean> f60061c;

    /* renamed from: d */
    private final AbstractC19518b<File, C19193bi> f60062d;

    /* renamed from: e */
    private final AbstractC19529m<File, IOException, C19193bi> f60063e;

    /* renamed from: f */
    private final int f60064f;

    /* JADX WARN: Multi-variable type inference failed */
    private C19496g(File file, FileWalkDirection fileWalkDirection, AbstractC19518b<? super File, Boolean> bVar, AbstractC19518b<? super File, C19193bi> bVar2, AbstractC19529m<? super File, ? super IOException, C19193bi> mVar, int i) {
        this.f60059a = file;
        this.f60060b = fileWalkDirection;
        this.f60061c = bVar;
        this.f60062d = bVar2;
        this.f60063e = mVar;
        this.f60064f = i;
    }

    /* synthetic */ C19496g(File file, FileWalkDirection fileWalkDirection, AbstractC19518b bVar, AbstractC19518b bVar2, AbstractC19529m mVar, int i, int i2, C19599u uVar) {
        this(file, (i2 & 2) != 0 ? FileWalkDirection.TOP_DOWN : fileWalkDirection, bVar, bVar2, mVar, (i2 & 32) != 0 ? Integer.MAX_VALUE : i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C19496g(@AbstractC21186d File start, @AbstractC21186d FileWalkDirection direction) {
        this(start, direction, null, null, null, 0, 32, null);
        C19563ae.m10736f(start, "start");
        C19563ae.m10736f(direction, "direction");
    }

    public /* synthetic */ C19496g(File file, FileWalkDirection fileWalkDirection, int i, C19599u uVar) {
        this(file, (i & 2) != 0 ? FileWalkDirection.TOP_DOWN : fileWalkDirection);
    }

    @Override // kotlin.sequences.AbstractC19710m
    @AbstractC21186d
    /* renamed from: a */
    public Iterator<File> mo9448a() {
        return new C19498b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\"\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0003H&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m10020e = {"Lkotlin/io/FileTreeWalk$WalkState;", "", "root", "Ljava/io/File;", "(Ljava/io/File;)V", "getRoot", "()Ljava/io/File;", "step", "kotlin-stdlib"})
    /* renamed from: kotlin.io.g$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC19502c {
        @AbstractC21186d

        /* renamed from: a */
        private final File f60078a;

        @AbstractC21187e
        /* renamed from: a */
        public abstract File mo10886a();

        public AbstractC19502c(@AbstractC21186d File root) {
            C19563ae.m10736f(root, "root");
            this.f60078a = root;
        }

        @AbstractC21186d
        /* renamed from: b */
        public final File m10885b() {
            return this.f60078a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\"\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m10020e = {"Lkotlin/io/FileTreeWalk$DirectoryState;", "Lkotlin/io/FileTreeWalk$WalkState;", "rootDir", "Ljava/io/File;", "(Ljava/io/File;)V", "kotlin-stdlib"})
    /* renamed from: kotlin.io.g$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC19497a extends AbstractC19502c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AbstractC19497a(@AbstractC21186d File rootDir) {
            super(rootDir);
            C19563ae.m10736f(rootDir, "rootDir");
            if (C19198bn.f59811a) {
                boolean isDirectory = rootDir.isDirectory();
                if (C19198bn.f59811a && !isDirectory) {
                    throw new AssertionError("rootDir must be verified to be directory beforehand.");
                }
            }
        }
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\r\u000e\u000fB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0007\u001a\u00020\bH\u0014J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0082\u0010R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m10020e = {"Lkotlin/io/FileTreeWalk$FileTreeWalkIterator;", "Lkotlin/collections/AbstractIterator;", "Ljava/io/File;", "(Lkotlin/io/FileTreeWalk;)V", TransferTable.f7661e, "Ljava/util/ArrayDeque;", "Lkotlin/io/FileTreeWalk$WalkState;", "computeNext", "", "directoryState", "Lkotlin/io/FileTreeWalk$DirectoryState;", "root", "gotoNext", "BottomUpDirectoryState", "SingleFileState", "TopDownDirectoryState", "kotlin-stdlib"})
    /* renamed from: kotlin.io.g$b */
    /* loaded from: classes.dex */
    private final class C19498b extends AbstractC19231b<File> {

        /* renamed from: b */
        private final ArrayDeque<AbstractC19502c> f60066b = new ArrayDeque<>();

        public C19498b() {
            if (C19496g.this.f60059a.isDirectory()) {
                this.f60066b.push(m10888a(C19496g.this.f60059a));
            } else if (C19496g.this.f60059a.isFile()) {
                this.f60066b.push(new C19500b(this, C19496g.this.f60059a));
            } else {
                m13672b();
            }
        }

        @Override // kotlin.collections.AbstractC19231b
        /* renamed from: a */
        protected void mo10277a() {
            File c = m10887c();
            if (c != null) {
                m13673a((C19498b) c);
            } else {
                m13672b();
            }
        }

        /* renamed from: a */
        private final AbstractC19497a m10888a(File file) {
            int i = C19503h.f60079a[C19496g.this.f60060b.ordinal()];
            if (i == 1) {
                return new C19501c(this, file);
            }
            if (i == 2) {
                return new C19499a(this, file);
            }
            throw new NoWhenBranchMatchedException();
        }

        /* renamed from: c */
        private final File m10887c() {
            File a;
            while (true) {
                AbstractC19502c peek = this.f60066b.peek();
                if (peek == null) {
                    return null;
                }
                a = peek.mo10886a();
                if (a == null) {
                    this.f60066b.pop();
                } else if (C19563ae.m10758a(a, peek.m10885b()) || !a.isDirectory() || this.f60066b.size() >= C19496g.this.f60064f) {
                    break;
                } else {
                    this.f60066b.push(m10888a(a));
                }
            }
            return a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\n\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m10020e = {"Lkotlin/io/FileTreeWalk$FileTreeWalkIterator$BottomUpDirectoryState;", "Lkotlin/io/FileTreeWalk$DirectoryState;", "rootDir", "Ljava/io/File;", "(Lkotlin/io/FileTreeWalk$FileTreeWalkIterator;Ljava/io/File;)V", C2789f.f5748a, "", "fileIndex", "", "fileList", "", "[Ljava/io/File;", "rootVisited", "step", "kotlin-stdlib"})
        /* renamed from: kotlin.io.g$b$a */
        /* loaded from: classes.dex */
        public final class C19499a extends AbstractC19497a {

            /* renamed from: a */
            final /* synthetic */ C19498b f60067a;

            /* renamed from: b */
            private boolean f60068b;

            /* renamed from: c */
            private File[] f60069c;

            /* renamed from: d */
            private int f60070d;

            /* renamed from: e */
            private boolean f60071e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C19499a(C19498b bVar, @AbstractC21186d File rootDir) {
                super(rootDir);
                C19563ae.m10736f(rootDir, "rootDir");
                this.f60067a = bVar;
            }

            @Override // kotlin.p507io.C19496g.AbstractC19502c
            @AbstractC21187e
            /* renamed from: a */
            public File mo10886a() {
                if (!this.f60071e && this.f60069c == null) {
                    AbstractC19518b bVar = C19496g.this.f60061c;
                    if (bVar != null && !((Boolean) bVar.invoke(m10885b())).booleanValue()) {
                        return null;
                    }
                    this.f60069c = m10885b().listFiles();
                    if (this.f60069c == null) {
                        AbstractC19529m mVar = C19496g.this.f60063e;
                        if (mVar != null) {
                            C19193bi biVar = (C19193bi) mVar.invoke(m10885b(), new AccessDeniedException(m10885b(), null, "Cannot list files in a directory", 2, null));
                        }
                        this.f60071e = true;
                    }
                }
                File[] fileArr = this.f60069c;
                if (fileArr != null) {
                    int i = this.f60070d;
                    if (fileArr == null) {
                        C19563ae.m10770a();
                    }
                    if (i < fileArr.length) {
                        File[] fileArr2 = this.f60069c;
                        if (fileArr2 == null) {
                            C19563ae.m10770a();
                        }
                        int i2 = this.f60070d;
                        this.f60070d = i2 + 1;
                        return fileArr2[i2];
                    }
                }
                if (!this.f60068b) {
                    this.f60068b = true;
                    return m10885b();
                }
                AbstractC19518b bVar2 = C19496g.this.f60062d;
                if (bVar2 != null) {
                    C19193bi biVar2 = (C19193bi) bVar2.invoke(m10885b());
                }
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\n\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, m10020e = {"Lkotlin/io/FileTreeWalk$FileTreeWalkIterator$TopDownDirectoryState;", "Lkotlin/io/FileTreeWalk$DirectoryState;", "rootDir", "Ljava/io/File;", "(Lkotlin/io/FileTreeWalk$FileTreeWalkIterator;Ljava/io/File;)V", "fileIndex", "", "fileList", "", "[Ljava/io/File;", "rootVisited", "", "step", "kotlin-stdlib"})
        /* renamed from: kotlin.io.g$b$c */
        /* loaded from: classes.dex */
        public final class C19501c extends AbstractC19497a {

            /* renamed from: a */
            final /* synthetic */ C19498b f60074a;

            /* renamed from: b */
            private boolean f60075b;

            /* renamed from: c */
            private File[] f60076c;

            /* renamed from: d */
            private int f60077d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C19501c(C19498b bVar, @AbstractC21186d File rootDir) {
                super(rootDir);
                C19563ae.m10736f(rootDir, "rootDir");
                this.f60074a = bVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:34:0x008b, code lost:
                if (r0.length == 0) goto L35;
             */
            @Override // kotlin.p507io.C19496g.AbstractC19502c
            @org.jetbrains.annotations.AbstractC21187e
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.io.File mo10886a() {
                /*
                    r10 = this;
                    boolean r0 = r10.f60075b
                    r1 = 0
                    if (r0 != 0) goto L28
                    kotlin.io.g$b r0 = r10.f60074a
                    kotlin.io.g r0 = kotlin.p507io.C19496g.this
                    kotlin.jvm.a.b r0 = kotlin.p507io.C19496g.m10897a(r0)
                    if (r0 == 0) goto L20
                    java.io.File r2 = r10.m10885b()
                    java.lang.Object r0 = r0.invoke(r2)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 != 0) goto L20
                    return r1
                L20:
                    r0 = 1
                    r10.f60075b = r0
                    java.io.File r0 = r10.m10885b()
                    return r0
                L28:
                    java.io.File[] r0 = r10.f60076c
                    if (r0 == 0) goto L4c
                    int r2 = r10.f60077d
                    if (r0 != 0) goto L33
                    kotlin.jvm.internal.C19563ae.m10770a()
                L33:
                    int r0 = r0.length
                    if (r2 >= r0) goto L37
                    goto L4c
                L37:
                    kotlin.io.g$b r0 = r10.f60074a
                    kotlin.io.g r0 = kotlin.p507io.C19496g.this
                    kotlin.jvm.a.b r0 = kotlin.p507io.C19496g.m10892c(r0)
                    if (r0 == 0) goto L4b
                    java.io.File r2 = r10.m10885b()
                    java.lang.Object r0 = r0.invoke(r2)
                    kotlin.bi r0 = (kotlin.C19193bi) r0
                L4b:
                    return r1
                L4c:
                    java.io.File[] r0 = r10.f60076c
                    if (r0 != 0) goto La2
                    java.io.File r0 = r10.m10885b()
                    java.io.File[] r0 = r0.listFiles()
                    r10.f60076c = r0
                    java.io.File[] r0 = r10.f60076c
                    if (r0 != 0) goto L81
                    kotlin.io.g$b r0 = r10.f60074a
                    kotlin.io.g r0 = kotlin.p507io.C19496g.this
                    kotlin.jvm.a.m r0 = kotlin.p507io.C19496g.m10894b(r0)
                    if (r0 == 0) goto L81
                    java.io.File r2 = r10.m10885b()
                    kotlin.io.AccessDeniedException r9 = new kotlin.io.AccessDeniedException
                    java.io.File r4 = r10.m10885b()
                    r5 = 0
                    r7 = 2
                    r8 = 0
                    java.lang.String r6 = "Cannot list files in a directory"
                    r3 = r9
                    r3.<init>(r4, r5, r6, r7, r8)
                    java.lang.Object r0 = r0.invoke(r2, r9)
                    kotlin.bi r0 = (kotlin.C19193bi) r0
                L81:
                    java.io.File[] r0 = r10.f60076c
                    if (r0 == 0) goto L8d
                    if (r0 != 0) goto L8a
                    kotlin.jvm.internal.C19563ae.m10770a()
                L8a:
                    int r0 = r0.length
                    if (r0 != 0) goto La2
                L8d:
                    kotlin.io.g$b r0 = r10.f60074a
                    kotlin.io.g r0 = kotlin.p507io.C19496g.this
                    kotlin.jvm.a.b r0 = kotlin.p507io.C19496g.m10892c(r0)
                    if (r0 == 0) goto La1
                    java.io.File r2 = r10.m10885b()
                    java.lang.Object r0 = r0.invoke(r2)
                    kotlin.bi r0 = (kotlin.C19193bi) r0
                La1:
                    return r1
                La2:
                    java.io.File[] r0 = r10.f60076c
                    if (r0 != 0) goto La9
                    kotlin.jvm.internal.C19563ae.m10770a()
                La9:
                    int r1 = r10.f60077d
                    int r2 = r1 + 1
                    r10.f60077d = r2
                    r0 = r0[r1]
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.p507io.C19496g.C19498b.C19501c.mo10886a():java.io.File");
            }
        }

        @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, m10020e = {"Lkotlin/io/FileTreeWalk$FileTreeWalkIterator$SingleFileState;", "Lkotlin/io/FileTreeWalk$WalkState;", "rootFile", "Ljava/io/File;", "(Lkotlin/io/FileTreeWalk$FileTreeWalkIterator;Ljava/io/File;)V", "visited", "", "step", "kotlin-stdlib"})
        /* renamed from: kotlin.io.g$b$b */
        /* loaded from: classes.dex */
        private final class C19500b extends AbstractC19502c {

            /* renamed from: a */
            final /* synthetic */ C19498b f60072a;

            /* renamed from: b */
            private boolean f60073b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C19500b(C19498b bVar, @AbstractC21186d File rootFile) {
                super(rootFile);
                C19563ae.m10736f(rootFile, "rootFile");
                this.f60072a = bVar;
                if (C19198bn.f59811a) {
                    boolean isFile = rootFile.isFile();
                    if (C19198bn.f59811a && !isFile) {
                        throw new AssertionError("rootFile must be verified to be file beforehand.");
                    }
                }
            }

            @Override // kotlin.p507io.C19496g.AbstractC19502c
            @AbstractC21187e
            /* renamed from: a */
            public File mo10886a() {
                if (this.f60073b) {
                    return null;
                }
                this.f60073b = true;
                return m10885b();
            }
        }
    }

    @AbstractC21186d
    /* renamed from: a */
    public final C19496g m10896a(@AbstractC21186d AbstractC19518b<? super File, Boolean> function) {
        C19563ae.m10736f(function, "function");
        return new C19496g(this.f60059a, this.f60060b, function, this.f60062d, this.f60063e, this.f60064f);
    }

    @AbstractC21186d
    /* renamed from: b */
    public final C19496g m10893b(@AbstractC21186d AbstractC19518b<? super File, C19193bi> function) {
        C19563ae.m10736f(function, "function");
        return new C19496g(this.f60059a, this.f60060b, this.f60061c, function, this.f60063e, this.f60064f);
    }

    @AbstractC21186d
    /* renamed from: a */
    public final C19496g m10895a(@AbstractC21186d AbstractC19529m<? super File, ? super IOException, C19193bi> function) {
        C19563ae.m10736f(function, "function");
        return new C19496g(this.f60059a, this.f60060b, this.f60061c, this.f60062d, function, this.f60064f);
    }

    @AbstractC21186d
    /* renamed from: a */
    public final C19496g m10898a(int i) {
        if (i > 0) {
            return new C19496g(this.f60059a, this.f60060b, this.f60061c, this.f60062d, this.f60063e, i);
        }
        throw new IllegalArgumentException("depth must be positive, but was " + i + '.');
    }
}
