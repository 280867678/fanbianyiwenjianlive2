package kotlin.p507io;

import java.util.ArrayList;
import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.p509a.AbstractC19518b;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m10020e = {"<anonymous>", "", "it", "", "invoke"})
/* renamed from: kotlin.io.FilesKt__FileReadWriteKt$readLines$1 */
/* loaded from: classes.dex */
final class FilesKt__FileReadWriteKt$readLines$1 extends Lambda implements AbstractC19518b<String, C19193bi> {
    final /* synthetic */ ArrayList $result;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilesKt__FileReadWriteKt$readLines$1(ArrayList arrayList) {
        super(1);
        this.$result = arrayList;
    }

    @Override // kotlin.jvm.p509a.AbstractC19518b
    public /* bridge */ /* synthetic */ C19193bi invoke(String str) {
        invoke2(str);
        return C19193bi.f59810a;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(@AbstractC21186d String it2) {
        C19563ae.m10736f(it2, "it");
        this.$result.add(it2);
    }
}
