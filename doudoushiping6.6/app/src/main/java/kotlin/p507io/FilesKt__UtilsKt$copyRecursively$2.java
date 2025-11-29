package kotlin.p507io;

import com.one.cucumber.constants.C8899c;
import java.io.File;
import java.io.IOException;
import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, m10020e = {"<anonymous>", "", C8899c.C8901b.f28961f, "Ljava/io/File;", C8899c.C8901b.f28960e, "Ljava/io/IOException;", "invoke"})
/* renamed from: kotlin.io.FilesKt__UtilsKt$copyRecursively$2 */
/* loaded from: classes.dex */
final class FilesKt__UtilsKt$copyRecursively$2 extends Lambda implements AbstractC19529m<File, IOException, C19193bi> {
    final /* synthetic */ AbstractC19529m $onError;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilesKt__UtilsKt$copyRecursively$2(AbstractC19529m mVar) {
        super(2);
        this.$onError = mVar;
    }

    @Override // kotlin.jvm.p509a.AbstractC19529m
    public /* bridge */ /* synthetic */ C19193bi invoke(File file, IOException iOException) {
        invoke2(file, iOException);
        return C19193bi.f59810a;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(@AbstractC21186d File f, @AbstractC21186d IOException e) {
        C19563ae.m10736f(f, "f");
        C19563ae.m10736f(e, "e");
        if (((OnErrorAction) this.$onError.invoke(f, e)) == OnErrorAction.TERMINATE) {
            throw new TerminateException(f);
        }
    }
}
