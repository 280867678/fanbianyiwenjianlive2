package kotlin.p507io;

import java.io.File;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0007"}, m10020e = {"walk", "Lkotlin/io/FileTreeWalk;", "Ljava/io/File;", "direction", "Lkotlin/io/FileWalkDirection;", "walkBottomUp", "walkTopDown", "kotlin-stdlib"}, m10019f = "kotlin/io/FilesKt", m10017h = 1)
/* renamed from: kotlin.io.l */
/* loaded from: classes.dex */
class C19507l extends C19506k {
    /* renamed from: a */
    public static /* synthetic */ C19496g m10848a(File file, FileWalkDirection fileWalkDirection, int i, Object obj) {
        if ((i & 1) != 0) {
            fileWalkDirection = FileWalkDirection.TOP_DOWN;
        }
        return C19504i.m10849a(file, fileWalkDirection);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final C19496g m10849a(@AbstractC21186d File walk, @AbstractC21186d FileWalkDirection direction) {
        C19563ae.m10736f(walk, "$this$walk");
        C19563ae.m10736f(direction, "direction");
        return new C19496g(walk, direction);
    }

    @AbstractC21186d
    /* renamed from: f */
    public static final C19496g m10847f(@AbstractC21186d File walkTopDown) {
        C19563ae.m10736f(walkTopDown, "$this$walkTopDown");
        return C19504i.m10849a(walkTopDown, FileWalkDirection.TOP_DOWN);
    }

    @AbstractC21186d
    /* renamed from: g */
    public static final C19496g m10846g(@AbstractC21186d File walkBottomUp) {
        C19563ae.m10736f(walkBottomUp, "$this$walkBottomUp");
        return C19504i.m10849a(walkBottomUp, FileWalkDirection.BOTTOM_UP);
    }
}
