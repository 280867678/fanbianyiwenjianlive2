package kotlin.p512k;

import com.umeng.commonsdk.proguard.C16041ao;
import java.util.concurrent.TimeUnit;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.C19563ae;
import org.fourthline.cling.support.messagebox.parser.MessageElement;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u0003H\u0001¨\u0006\u0004"}, m10020e = {"shortName", "", "Ljava/util/concurrent/TimeUnit;", "Lkotlin/time/DurationUnit;", "kotlin-stdlib"}, m10019f = "kotlin/time/DurationUnitKt", m10017h = 1)
/* renamed from: kotlin.k.l */
/* loaded from: classes.dex */
class C19628l extends C19627k {
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    @AbstractC21186d
    /* renamed from: a */
    public static final String m10433a(@AbstractC21186d TimeUnit shortName) {
        C19563ae.m10736f(shortName, "$this$shortName");
        switch (C19626j.f60189a[shortName.ordinal()]) {
            case 1:
                return "ns";
            case 2:
                return "us";
            case 3:
                return "ms";
            case 4:
                return C16041ao.f49863ap;
            case 5:
                return MessageElement.XPATH_PREFIX;
            case 6:
                return "h";
            case 7:
                return "d";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
