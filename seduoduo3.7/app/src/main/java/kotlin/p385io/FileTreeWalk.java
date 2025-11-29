package kotlin.p385io;

import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin._Assertions;
import kotlin.collections.AbstractIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FileTreeWalk.kt */
/* renamed from: kotlin.io.FileTreeWalk */
/* loaded from: classes.dex */
public final class FileTreeWalk implements Sequence<File> {

    /* renamed from: a */
    public final File f40480a;

    /* renamed from: b */
    public final FileWalkDirection f40481b;

    /* renamed from: c */
    public final Function1<File, Boolean> f40482c;

    /* renamed from: d */
    public final Function1<File, Unit> f40483d;

    /* renamed from: e */
    public final Function2<File, IOException, Unit> f40484e;

    /* renamed from: f */
    public final int f40485f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileTreeWalk.kt */
    /* renamed from: kotlin.io.FileTreeWalk$DirectoryState */
    /* loaded from: classes.dex */
    public static abstract class DirectoryState extends WalkState {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DirectoryState(@NotNull File rootDir) {
            super(rootDir);
            Intrinsics.m3923c(rootDir, "rootDir");
            if (_Assertions.f40227a) {
                boolean isDirectory = rootDir.isDirectory();
                if (_Assertions.f40227a && !isDirectory) {
                    throw new AssertionError("rootDir must be verified to be directory beforehand.");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileTreeWalk.kt */
    /* renamed from: kotlin.io.FileTreeWalk$WalkState */
    /* loaded from: classes.dex */
    public static abstract class WalkState {
        @NotNull

        /* renamed from: a */
        public final File f40496a;

        public WalkState(@NotNull File root) {
            Intrinsics.m3923c(root, "root");
            this.f40496a = root;
        }

        @NotNull
        /* renamed from: a */
        public final File m3971a() {
            return this.f40496a;
        }

        @Nullable
        /* renamed from: b */
        public abstract File mo3970b();
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<File> iterator() {
        return new FileTreeWalkIterator();
    }

    /* compiled from: FileTreeWalk.kt */
    /* renamed from: kotlin.io.FileTreeWalk$FileTreeWalkIterator */
    /* loaded from: classes.dex */
    private final class FileTreeWalkIterator extends AbstractIterator<File> {

        /* renamed from: c */
        public final ArrayDeque<WalkState> f40486c = new ArrayDeque<>();

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: FileTreeWalk.kt */
        /* renamed from: kotlin.io.FileTreeWalk$FileTreeWalkIterator$BottomUpDirectoryState */
        /* loaded from: classes.dex */
        public final class BottomUpDirectoryState extends DirectoryState {

            /* renamed from: b */
            public boolean f40487b;

            /* renamed from: c */
            public File[] f40488c;

            /* renamed from: d */
            public int f40489d;

            /* renamed from: e */
            public boolean f40490e;
            public final /* synthetic */ FileTreeWalkIterator this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BottomUpDirectoryState(@NotNull FileTreeWalkIterator fileTreeWalkIterator, File rootDir) {
                super(rootDir);
                Intrinsics.m3923c(rootDir, "rootDir");
                this.this$0 = fileTreeWalkIterator;
            }

            @Override // kotlin.p385io.FileTreeWalk.WalkState
            @Nullable
            /* renamed from: b */
            public File mo3970b() {
                if (!this.f40490e && this.f40488c == null) {
                    Function1 function1 = FileTreeWalk.this.f40482c;
                    if (function1 != null && !((Boolean) function1.mo238a(m3971a())).booleanValue()) {
                        return null;
                    }
                    this.f40488c = m3971a().listFiles();
                    if (this.f40488c == null) {
                        Function2 function2 = FileTreeWalk.this.f40484e;
                        if (function2 != null) {
                            Unit unit = (Unit) function2.mo3665b(m3971a(), new AccessDeniedException(m3971a(), null, "Cannot list files in a directory", 2, null));
                        }
                        this.f40490e = true;
                    }
                }
                File[] fileArr = this.f40488c;
                if (fileArr != null) {
                    int i = this.f40489d;
                    Intrinsics.m3934a(fileArr);
                    if (i < fileArr.length) {
                        File[] fileArr2 = this.f40488c;
                        Intrinsics.m3934a(fileArr2);
                        int i2 = this.f40489d;
                        this.f40489d = i2 + 1;
                        return fileArr2[i2];
                    }
                }
                if (!this.f40487b) {
                    this.f40487b = true;
                    return m3971a();
                }
                Function1 function12 = FileTreeWalk.this.f40483d;
                if (function12 != null) {
                    Unit unit2 = (Unit) function12.mo238a(m3971a());
                }
                return null;
            }
        }

        /* compiled from: FileTreeWalk.kt */
        /* renamed from: kotlin.io.FileTreeWalk$FileTreeWalkIterator$SingleFileState */
        /* loaded from: classes.dex */
        private final class SingleFileState extends WalkState {

            /* renamed from: b */
            public boolean f40491b;
            public final /* synthetic */ FileTreeWalkIterator this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SingleFileState(@NotNull FileTreeWalkIterator fileTreeWalkIterator, File rootFile) {
                super(rootFile);
                Intrinsics.m3923c(rootFile, "rootFile");
                this.this$0 = fileTreeWalkIterator;
                if (_Assertions.f40227a) {
                    boolean isFile = rootFile.isFile();
                    if (_Assertions.f40227a && !isFile) {
                        throw new AssertionError("rootFile must be verified to be file beforehand.");
                    }
                }
            }

            @Override // kotlin.p385io.FileTreeWalk.WalkState
            @Nullable
            /* renamed from: b */
            public File mo3970b() {
                if (this.f40491b) {
                    return null;
                }
                this.f40491b = true;
                return m3971a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: FileTreeWalk.kt */
        /* renamed from: kotlin.io.FileTreeWalk$FileTreeWalkIterator$TopDownDirectoryState */
        /* loaded from: classes.dex */
        public final class TopDownDirectoryState extends DirectoryState {

            /* renamed from: b */
            public boolean f40492b;

            /* renamed from: c */
            public File[] f40493c;

            /* renamed from: d */
            public int f40494d;
            public final /* synthetic */ FileTreeWalkIterator this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TopDownDirectoryState(@NotNull FileTreeWalkIterator fileTreeWalkIterator, File rootDir) {
                super(rootDir);
                Intrinsics.m3923c(rootDir, "rootDir");
                this.this$0 = fileTreeWalkIterator;
            }

            /* JADX WARN: Code restructure failed: missing block: B:29:0x0087, code lost:
                if (r0.length == 0) goto L30;
             */
            @Override // kotlin.p385io.FileTreeWalk.WalkState
            @org.jetbrains.annotations.Nullable
            /* renamed from: b */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.io.File mo3970b() {
                /*
                    r10 = this;
                    boolean r0 = r10.f40492b
                    r1 = 0
                    if (r0 != 0) goto L28
                    kotlin.io.FileTreeWalk$FileTreeWalkIterator r0 = r10.this$0
                    kotlin.io.FileTreeWalk r0 = kotlin.p385io.FileTreeWalk.this
                    kotlin.jvm.functions.Function1 r0 = kotlin.p385io.FileTreeWalk.m3977c(r0)
                    if (r0 == 0) goto L20
                    java.io.File r2 = r10.m3971a()
                    java.lang.Object r0 = r0.mo238a(r2)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 != 0) goto L20
                    return r1
                L20:
                    r0 = 1
                    r10.f40492b = r0
                    java.io.File r0 = r10.m3971a()
                    return r0
                L28:
                    java.io.File[] r0 = r10.f40493c
                    if (r0 == 0) goto L4a
                    int r2 = r10.f40494d
                    kotlin.jvm.internal.Intrinsics.m3934a(r0)
                    int r0 = r0.length
                    if (r2 >= r0) goto L35
                    goto L4a
                L35:
                    kotlin.io.FileTreeWalk$FileTreeWalkIterator r0 = r10.this$0
                    kotlin.io.FileTreeWalk r0 = kotlin.p385io.FileTreeWalk.this
                    kotlin.jvm.functions.Function1 r0 = kotlin.p385io.FileTreeWalk.m3975e(r0)
                    if (r0 == 0) goto L49
                    java.io.File r2 = r10.m3971a()
                    java.lang.Object r0 = r0.mo238a(r2)
                    kotlin.Unit r0 = (kotlin.Unit) r0
                L49:
                    return r1
                L4a:
                    java.io.File[] r0 = r10.f40493c
                    if (r0 != 0) goto L9e
                    java.io.File r0 = r10.m3971a()
                    java.io.File[] r0 = r0.listFiles()
                    r10.f40493c = r0
                    java.io.File[] r0 = r10.f40493c
                    if (r0 != 0) goto L7f
                    kotlin.io.FileTreeWalk$FileTreeWalkIterator r0 = r10.this$0
                    kotlin.io.FileTreeWalk r0 = kotlin.p385io.FileTreeWalk.this
                    kotlin.jvm.functions.Function2 r0 = kotlin.p385io.FileTreeWalk.m3976d(r0)
                    if (r0 == 0) goto L7f
                    java.io.File r2 = r10.m3971a()
                    kotlin.io.AccessDeniedException r9 = new kotlin.io.AccessDeniedException
                    java.io.File r4 = r10.m3971a()
                    r5 = 0
                    r7 = 2
                    r8 = 0
                    java.lang.String r6 = "Cannot list files in a directory"
                    r3 = r9
                    r3.<init>(r4, r5, r6, r7, r8)
                    java.lang.Object r0 = r0.mo3665b(r2, r9)
                    kotlin.Unit r0 = (kotlin.Unit) r0
                L7f:
                    java.io.File[] r0 = r10.f40493c
                    if (r0 == 0) goto L89
                    kotlin.jvm.internal.Intrinsics.m3934a(r0)
                    int r0 = r0.length
                    if (r0 != 0) goto L9e
                L89:
                    kotlin.io.FileTreeWalk$FileTreeWalkIterator r0 = r10.this$0
                    kotlin.io.FileTreeWalk r0 = kotlin.p385io.FileTreeWalk.this
                    kotlin.jvm.functions.Function1 r0 = kotlin.p385io.FileTreeWalk.m3975e(r0)
                    if (r0 == 0) goto L9d
                    java.io.File r2 = r10.m3971a()
                    java.lang.Object r0 = r0.mo238a(r2)
                    kotlin.Unit r0 = (kotlin.Unit) r0
                L9d:
                    return r1
                L9e:
                    java.io.File[] r0 = r10.f40493c
                    kotlin.jvm.internal.Intrinsics.m3934a(r0)
                    int r1 = r10.f40494d
                    int r2 = r1 + 1
                    r10.f40494d = r2
                    r0 = r0[r1]
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.p385io.FileTreeWalk.FileTreeWalkIterator.TopDownDirectoryState.mo3970b():java.io.File");
            }
        }

        /* renamed from: kotlin.io.FileTreeWalk$FileTreeWalkIterator$WhenMappings */
        /* loaded from: classes.dex */
        public final /* synthetic */ class WhenMappings {

            /* renamed from: a */
            public static final /* synthetic */ int[] f40495a = new int[FileWalkDirection.values().length];

            static {
                f40495a[FileWalkDirection.TOP_DOWN.ordinal()] = 1;
                f40495a[FileWalkDirection.BOTTOM_UP.ordinal()] = 2;
            }
        }

        public FileTreeWalkIterator() {
            if (FileTreeWalk.this.f40480a.isDirectory()) {
                this.f40486c.push(m3973a(FileTreeWalk.this.f40480a));
            } else if (FileTreeWalk.this.f40480a.isFile()) {
                this.f40486c.push(new SingleFileState(this, FileTreeWalk.this.f40480a));
            } else {
                m4316c();
            }
        }

        @Override // kotlin.collections.AbstractIterator
        /* renamed from: a */
        public void mo3806a() {
            File f = m3972f();
            if (f != null) {
                m4317a((FileTreeWalkIterator) f);
            } else {
                m4316c();
            }
        }

        /* renamed from: f */
        public final File m3972f() {
            File b;
            while (true) {
                WalkState peek = this.f40486c.peek();
                if (peek == null) {
                    return null;
                }
                b = peek.mo3970b();
                if (b == null) {
                    this.f40486c.pop();
                } else if (Intrinsics.m3933a(b, peek.m3971a()) || !b.isDirectory() || this.f40486c.size() >= FileTreeWalk.this.f40485f) {
                    break;
                } else {
                    this.f40486c.push(m3973a(b));
                }
            }
            return b;
        }

        /* renamed from: a */
        public final DirectoryState m3973a(File file) {
            int i = WhenMappings.f40495a[FileTreeWalk.this.f40481b.ordinal()];
            if (i == 1) {
                return new TopDownDirectoryState(this, file);
            }
            if (i == 2) {
                return new BottomUpDirectoryState(this, file);
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
