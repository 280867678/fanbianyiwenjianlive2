package kotlin.collections;

import android.support.p014f.C0460a;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC19145ae;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.AbstractC19544e;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19576ar;
import kotlin.jvm.p509a.AbstractC19517a;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.sequences.AbstractC19710m;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000~\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0000\n\u0002\u0010&\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010(\n\u0002\u0010)\n\u0002\u0010'\n\u0002\b\n\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\u001a\u001e\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005\u001a1\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0007j\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u0005`\b\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005H\u0087\b\u001a_\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0007j\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u0005`\b\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u00052*\u0010\t\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000b0\n\"\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000b¢\u0006\u0002\u0010\f\u001a1\u0010\r\u001a\u001e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000ej\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u0005`\u000f\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005H\u0087\b\u001a_\u0010\r\u001a\u001e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000ej\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u0005`\u000f\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u00052*\u0010\t\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000b0\n\"\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000b¢\u0006\u0002\u0010\u0010\u001a\u0010\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0001H\u0001\u001a!\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005H\u0087\b\u001aO\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u00052*\u0010\t\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000b0\n\"\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000b¢\u0006\u0002\u0010\u0014\u001a!\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0016\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005H\u0087\b\u001aO\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0016\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u00052*\u0010\t\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000b0\n\"\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000b¢\u0006\u0002\u0010\u0014\u001a*\u0010\u0017\u001a\u0002H\u0004\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0018H\u0087\n¢\u0006\u0002\u0010\u0019\u001a*\u0010\u001a\u001a\u0002H\u0005\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0018H\u0087\n¢\u0006\u0002\u0010\u0019\u001a9\u0010\u001b\u001a\u00020\u001c\"\t\b\u0000\u0010\u0004¢\u0006\u0002\b\u001d\"\u0004\b\u0001\u0010\u0005*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\u0006\u0010\u001e\u001a\u0002H\u0004H\u0087\n¢\u0006\u0002\u0010\u001f\u001a1\u0010 \u001a\u00020\u001c\"\t\b\u0000\u0010\u0004¢\u0006\u0002\b\u001d*\u000e\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0002\b\u00030\u00032\u0006\u0010\u001e\u001a\u0002H\u0004H\u0087\b¢\u0006\u0002\u0010\u001f\u001a7\u0010!\u001a\u00020\u001c\"\u0004\b\u0000\u0010\u0004\"\t\b\u0001\u0010\u0005¢\u0006\u0002\b\u001d*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\u0006\u0010\"\u001a\u0002H\u0005H\u0087\b¢\u0006\u0002\u0010\u001f\u001aS\u0010#\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\u001e\u0010$\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0018\u0012\u0004\u0012\u00020\u001c0%H\u0086\b\u001aG\u0010&\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\u001c0%H\u0086\b\u001aS\u0010'\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\u001e\u0010$\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0018\u0012\u0004\u0012\u00020\u001c0%H\u0086\b\u001an\u0010(\u001a\u0002H)\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005\"\u0018\b\u0002\u0010)*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0004\u0012\u0006\b\u0000\u0012\u0002H\u00050\u0016*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\u0006\u0010*\u001a\u0002H)2\u001e\u0010$\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0018\u0012\u0004\u0012\u00020\u001c0%H\u0086\b¢\u0006\u0002\u0010+\u001an\u0010,\u001a\u0002H)\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005\"\u0018\b\u0002\u0010)*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0004\u0012\u0006\b\u0000\u0012\u0002H\u00050\u0016*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\u0006\u0010*\u001a\u0002H)2\u001e\u0010$\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0018\u0012\u0004\u0012\u00020\u001c0%H\u0086\b¢\u0006\u0002\u0010+\u001aG\u0010-\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u00020\u001c0%H\u0086\b\u001a;\u0010.\u001a\u0004\u0018\u0001H\u0005\"\t\b\u0000\u0010\u0004¢\u0006\u0002\b\u001d\"\u0004\b\u0001\u0010\u0005*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\u0006\u0010\u001e\u001a\u0002H\u0004H\u0087\n¢\u0006\u0002\u0010/\u001a@\u00100\u001a\u0002H\u0005\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\u0006\u0010\u001e\u001a\u0002H\u00042\f\u00101\u001a\b\u0012\u0004\u0012\u0002H\u000502H\u0087\b¢\u0006\u0002\u00103\u001a@\u00104\u001a\u0002H\u0005\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\u0006\u0010\u001e\u001a\u0002H\u00042\f\u00101\u001a\b\u0012\u0004\u0012\u0002H\u000502H\u0080\b¢\u0006\u0002\u00103\u001a@\u00105\u001a\u0002H\u0005\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00162\u0006\u0010\u001e\u001a\u0002H\u00042\f\u00101\u001a\b\u0012\u0004\u0012\u0002H\u000502H\u0086\b¢\u0006\u0002\u00103\u001a1\u00106\u001a\u0002H\u0005\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\u0006\u0010\u001e\u001a\u0002H\u0004H\u0007¢\u0006\u0002\u0010/\u001a<\u00107\u001a\u0002H8\"\u0014\b\u0000\u0010)*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003*\u0002H8\"\u0004\b\u0001\u00108*\u0002H)2\f\u00101\u001a\b\u0012\u0004\u0012\u0002H802H\u0087\b¢\u0006\u0002\u00109\u001a'\u0010:\u001a\u00020\u001c\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003H\u0087\b\u001a:\u0010;\u001a\u00020\u001c\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0012\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u0005\u0018\u00010\u0003H\u0087\b\u0082\u0002\u000e\n\f\b\u0000\u0012\u0002\u0018\u0001\u001a\u0004\b\u0003\u0010\u0000\u001a9\u0010<\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00180=\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003H\u0087\n\u001a<\u0010<\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050?0>\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0016H\u0087\n¢\u0006\u0002\b@\u001aY\u0010A\u001a\u000e\u0012\u0004\u0012\u0002H8\u0012\u0004\u0012\u0002H\u00050\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005\"\u0004\b\u0002\u00108*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\u001e\u0010B\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0018\u0012\u0004\u0012\u0002H80%H\u0086\b\u001at\u0010C\u001a\u0002H)\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005\"\u0004\b\u0002\u00108\"\u0018\b\u0003\u0010)*\u0012\u0012\u0006\b\u0000\u0012\u0002H8\u0012\u0006\b\u0000\u0012\u0002H\u00050\u0016*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\u0006\u0010*\u001a\u0002H)2\u001e\u0010B\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0018\u0012\u0004\u0012\u0002H80%H\u0086\b¢\u0006\u0002\u0010+\u001aY\u0010D\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H80\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005\"\u0004\b\u0002\u00108*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\u001e\u0010B\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0018\u0012\u0004\u0012\u0002H80%H\u0086\b\u001at\u0010E\u001a\u0002H)\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005\"\u0004\b\u0002\u00108\"\u0018\b\u0003\u0010)*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0004\u0012\u0006\b\u0000\u0012\u0002H80\u0016*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\u0006\u0010*\u001a\u0002H)2\u001e\u0010B\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0018\u0012\u0004\u0012\u0002H80%H\u0086\b¢\u0006\u0002\u0010+\u001a@\u0010F\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\u0006\u0010\u001e\u001a\u0002H\u0004H\u0087\u0002¢\u0006\u0002\u0010G\u001aH\u0010F\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\u000e\u0010H\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00040\nH\u0087\u0002¢\u0006\u0002\u0010I\u001aA\u0010F\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\f\u0010H\u001a\b\u0012\u0004\u0012\u0002H\u00040JH\u0087\u0002\u001aA\u0010F\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\f\u0010H\u001a\b\u0012\u0004\u0012\u0002H\u00040KH\u0087\u0002\u001a2\u0010L\u001a\u00020M\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00162\u0006\u0010\u001e\u001a\u0002H\u0004H\u0087\n¢\u0006\u0002\u0010N\u001a:\u0010L\u001a\u00020M\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00162\u000e\u0010H\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00040\nH\u0087\n¢\u0006\u0002\u0010O\u001a3\u0010L\u001a\u00020M\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00162\f\u0010H\u001a\b\u0012\u0004\u0012\u0002H\u00040JH\u0087\n\u001a3\u0010L\u001a\u00020M\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00162\f\u0010H\u001a\b\u0012\u0004\u0012\u0002H\u00040KH\u0087\n\u001a0\u0010P\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003H\u0000\u001a3\u0010Q\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0010\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u0005\u0018\u00010\u0003H\u0087\b\u001aT\u0010R\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\u001a\u0010\t\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000b0\nH\u0086\u0002¢\u0006\u0002\u0010S\u001aG\u0010R\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000bH\u0086\u0002\u001aM\u0010R\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000b0JH\u0086\u0002\u001aI\u0010R\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\u0014\u0010U\u001a\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003H\u0086\u0002\u001aM\u0010R\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000b0KH\u0086\u0002\u001aJ\u0010V\u001a\u00020M\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0004\u0012\u0006\b\u0000\u0012\u0002H\u00050\u00162\u001a\u0010\t\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000b0\nH\u0087\n¢\u0006\u0002\u0010W\u001a=\u0010V\u001a\u00020M\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0004\u0012\u0006\b\u0000\u0012\u0002H\u00050\u00162\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000bH\u0087\n\u001aC\u0010V\u001a\u00020M\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0004\u0012\u0006\b\u0000\u0012\u0002H\u00050\u00162\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000b0JH\u0087\n\u001a=\u0010V\u001a\u00020M\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0004\u0012\u0006\b\u0000\u0012\u0002H\u00050\u00162\u0012\u0010U\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003H\u0087\n\u001aC\u0010V\u001a\u00020M\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0004\u0012\u0006\b\u0000\u0012\u0002H\u00050\u00162\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000b0KH\u0087\n\u001aG\u0010X\u001a\u00020M\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0004\u0012\u0006\b\u0000\u0012\u0002H\u00050\u00162\u001a\u0010\t\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000b0\n¢\u0006\u0002\u0010W\u001a@\u0010X\u001a\u00020M\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0004\u0012\u0006\b\u0000\u0012\u0002H\u00050\u00162\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000b0J\u001a@\u0010X\u001a\u00020M\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0004\u0012\u0006\b\u0000\u0012\u0002H\u00050\u00162\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000b0K\u001a;\u0010Y\u001a\u0004\u0018\u0001H\u0005\"\t\b\u0000\u0010\u0004¢\u0006\u0002\b\u001d\"\u0004\b\u0001\u0010\u0005*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00162\u0006\u0010\u001e\u001a\u0002H\u0004H\u0087\b¢\u0006\u0002\u0010/\u001a:\u0010Z\u001a\u00020M\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00162\u0006\u0010\u001e\u001a\u0002H\u00042\u0006\u0010\"\u001a\u0002H\u0005H\u0087\n¢\u0006\u0002\u0010[\u001a;\u0010\\\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000b0\n¢\u0006\u0002\u0010\u0014\u001aQ\u0010\\\u001a\u0002H)\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005\"\u0018\b\u0002\u0010)*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0004\u0012\u0006\b\u0000\u0012\u0002H\u00050\u0016*\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000b0\n2\u0006\u0010*\u001a\u0002H)¢\u0006\u0002\u0010]\u001a4\u0010\\\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000b0J\u001aO\u0010\\\u001a\u0002H)\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005\"\u0018\b\u0002\u0010)*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0004\u0012\u0006\b\u0000\u0012\u0002H\u00050\u0016*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000b0J2\u0006\u0010*\u001a\u0002H)¢\u0006\u0002\u0010^\u001a2\u0010\\\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003H\u0007\u001aM\u0010\\\u001a\u0002H)\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005\"\u0018\b\u0002\u0010)*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0004\u0012\u0006\b\u0000\u0012\u0002H\u00050\u0016*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u00032\u0006\u0010*\u001a\u0002H)H\u0007¢\u0006\u0002\u0010_\u001a4\u0010\\\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000b0K\u001aO\u0010\\\u001a\u0002H)\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005\"\u0018\b\u0002\u0010)*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0004\u0012\u0006\b\u0000\u0012\u0002H\u00050\u0016*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000b0K2\u0006\u0010*\u001a\u0002H)¢\u0006\u0002\u0010`\u001a2\u0010a\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0016\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003H\u0007\u001a1\u0010b\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u000b\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0018H\u0087\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006c"}, m10020e = {"INT_MAX_POWER_OF_TWO", "", "emptyMap", "", "K", C0460a.f1906el, "hashMapOf", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "pairs", "", "Lkotlin/Pair;", "([Lkotlin/Pair;)Ljava/util/HashMap;", "linkedMapOf", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "([Lkotlin/Pair;)Ljava/util/LinkedHashMap;", "mapCapacity", "expectedSize", "mapOf", "([Lkotlin/Pair;)Ljava/util/Map;", "mutableMapOf", "", "component1", "", "(Ljava/util/Map$Entry;)Ljava/lang/Object;", "component2", "contains", "", "Lkotlin/internal/OnlyInputTypes;", TransferTable.f7663g, "(Ljava/util/Map;Ljava/lang/Object;)Z", "containsKey", "containsValue", "value", "filter", "predicate", "Lkotlin/Function1;", "filterKeys", "filterNot", "filterNotTo", "M", "destination", "(Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)Ljava/util/Map;", "filterTo", "filterValues", "get", "(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;", "getOrElse", "defaultValue", "Lkotlin/Function0;", "(Ljava/util/Map;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "getOrElseNullable", "getOrPut", "getValue", "ifEmpty", "R", "(Ljava/util/Map;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "isNotEmpty", "isNullOrEmpty", "iterator", "", "", "", "mutableIterator", "mapKeys", "transform", "mapKeysTo", "mapValues", "mapValuesTo", "minus", "(Ljava/util/Map;Ljava/lang/Object;)Ljava/util/Map;", "keys", "(Ljava/util/Map;[Ljava/lang/Object;)Ljava/util/Map;", "", "Lkotlin/sequences/Sequence;", "minusAssign", "", "(Ljava/util/Map;Ljava/lang/Object;)V", "(Ljava/util/Map;[Ljava/lang/Object;)V", "optimizeReadOnlyMap", "orEmpty", "plus", "(Ljava/util/Map;[Lkotlin/Pair;)Ljava/util/Map;", "pair", "map", "plusAssign", "(Ljava/util/Map;[Lkotlin/Pair;)V", "putAll", "remove", "set", "(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Object;)V", "toMap", "([Lkotlin/Pair;Ljava/util/Map;)Ljava/util/Map;", "(Ljava/lang/Iterable;Ljava/util/Map;)Ljava/util/Map;", "(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;", "(Lkotlin/sequences/Sequence;Ljava/util/Map;)Ljava/util/Map;", "toMutableMap", "toPair", "kotlin-stdlib"}, m10019f = "kotlin/collections/MapsKt", m10017h = 1)
/* renamed from: kotlin.collections.ax */
/* loaded from: classes.dex */
public class C19228ax extends C19227aw {

    /* renamed from: a */
    private static final int f59826a = 1073741824;

    @AbstractC21186d
    /* renamed from: a */
    public static final <K, V> Map<K, V> m13766a() {
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        if (emptyMap != null) {
            return emptyMap;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<K, V>");
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final <K, V> Map<K, V> m13737b(@AbstractC21186d Pair<? extends K, ? extends V>... pairs) {
        C19563ae.m10736f(pairs, "pairs");
        return pairs.length > 0 ? C19225au.m13749a(pairs, new LinkedHashMap(C19225au.m13765a(pairs.length))) : C19225au.m13766a();
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final <K, V> Map<K, V> m13748b() {
        return C19225au.m13766a();
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC19477f
    /* renamed from: c */
    private static final <K, V> Map<K, V> m13736c() {
        return new LinkedHashMap();
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final <K, V> Map<K, V> m13725c(@AbstractC21186d Pair<? extends K, ? extends V>... pairs) {
        C19563ae.m10736f(pairs, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C19225au.m13765a(pairs.length));
        C19225au.m13752a((Map) linkedHashMap, (Pair[]) pairs);
        return linkedHashMap;
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC19477f
    /* renamed from: d */
    private static final <K, V> HashMap<K, V> m13724d() {
        return new HashMap<>();
    }

    @AbstractC21186d
    /* renamed from: d */
    public static final <K, V> HashMap<K, V> m13717d(@AbstractC21186d Pair<? extends K, ? extends V>... pairs) {
        C19563ae.m10736f(pairs, "pairs");
        HashMap<K, V> hashMap = new HashMap<>(C19225au.m13765a(pairs.length));
        C19225au.m13752a((Map) hashMap, (Pair[]) pairs);
        return hashMap;
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC19477f
    /* renamed from: e */
    private static final <K, V> LinkedHashMap<K, V> m13716e() {
        return new LinkedHashMap<>();
    }

    @AbstractC21186d
    /* renamed from: e */
    public static final <K, V> LinkedHashMap<K, V> m13710e(@AbstractC21186d Pair<? extends K, ? extends V>... pairs) {
        C19563ae.m10736f(pairs, "pairs");
        return (LinkedHashMap) C19225au.m13749a(pairs, new LinkedHashMap(C19225au.m13765a(pairs.length)));
    }

    @AbstractC19145ae
    /* renamed from: a */
    public static final int m13765a(int i) {
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return i + (i / 3);
        }
        return Integer.MAX_VALUE;
    }

    @AbstractC19477f
    /* renamed from: f */
    private static final <K, V> boolean m13709f(@AbstractC21186d Map<? extends K, ? extends V> map) {
        return !map.isEmpty();
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: g */
    private static final <K, V> boolean m13705g(@AbstractC21187e Map<? extends K, ? extends V> map) {
        return map == null || map.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC19477f
    /* renamed from: h */
    private static final <K, V> Map<K, V> m13702h(@AbstractC21187e Map<K, ? extends V> map) {
        return map != 0 ? map : C19225au.m13766a();
    }

    /* JADX WARN: Incorrect types in method signature: <M::Ljava/util/Map<**>;:TR;R:Ljava/lang/Object;>(TM;Lkotlin/jvm/a/a<+TR;>;)TR; */
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: a */
    private static final Object m13755a(Map map, AbstractC19517a aVar) {
        return map.isEmpty() ? aVar.invoke() : map;
    }

    @AbstractC19477f
    /* renamed from: d */
    private static final <K, V> boolean m13721d(@AbstractC21186d Map<? extends K, ? extends V> contains, K k) {
        C19563ae.m10736f(contains, "$this$contains");
        return contains.containsKey(k);
    }

    @AbstractC19477f
    /* renamed from: e */
    private static final <K, V> V m13713e(@AbstractC21186d Map<? extends K, ? extends V> get, K k) {
        C19563ae.m10736f(get, "$this$get");
        return get.get(k);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final <K, V> void m13760a(@AbstractC21186d Map<K, V> set, K k, V v) {
        C19563ae.m10736f(set, "$this$set");
        set.put(k, v);
    }

    @AbstractC19477f
    /* renamed from: f */
    private static final <K> boolean m13708f(@AbstractC21186d Map<? extends K, ?> map, K k) {
        if (map != null) {
            return map.containsKey(k);
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<K, *>");
    }

    @AbstractC19477f
    /* renamed from: g */
    private static final <K, V> boolean m13704g(@AbstractC21186d Map<K, ? extends V> map, V v) {
        return map.containsValue(v);
    }

    @AbstractC19477f
    /* renamed from: h */
    private static final <K, V> V m13701h(@AbstractC21186d Map<? extends K, V> map, K k) {
        if (map != null) {
            return (V) C19576ar.m10625t(map).remove(k);
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final <K, V> K m13762a(@AbstractC21186d Map.Entry<? extends K, ? extends V> component1) {
        C19563ae.m10736f(component1, "$this$component1");
        return component1.getKey();
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final <K, V> V m13747b(@AbstractC21186d Map.Entry<? extends K, ? extends V> component2) {
        C19563ae.m10736f(component2, "$this$component2");
        return component2.getValue();
    }

    @AbstractC19477f
    /* renamed from: c */
    private static final <K, V> Pair<K, V> m13735c(@AbstractC21186d Map.Entry<? extends K, ? extends V> entry) {
        return new Pair<>(entry.getKey(), entry.getValue());
    }

    @AbstractC19477f
    /* renamed from: c */
    private static final <K, V> V m13731c(@AbstractC21186d Map<K, ? extends V> map, K k, AbstractC19517a<? extends V> aVar) {
        V v = map.get(k);
        return v != null ? v : aVar.invoke();
    }

    /* renamed from: a */
    public static final <K, V> V m13759a(@AbstractC21186d Map<K, ? extends V> getOrElseNullable, K k, @AbstractC21186d AbstractC19517a<? extends V> defaultValue) {
        C19563ae.m10736f(getOrElseNullable, "$this$getOrElseNullable");
        C19563ae.m10736f(defaultValue, "defaultValue");
        V v = getOrElseNullable.get(k);
        return (v != null || getOrElseNullable.containsKey(k)) ? v : defaultValue.invoke();
    }

    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: b */
    public static final <K, V> V m13745b(@AbstractC21186d Map<K, ? extends V> getValue, K k) {
        C19563ae.m10736f(getValue, "$this$getValue");
        return (V) C19225au.m13777a(getValue, k);
    }

    /* renamed from: b */
    public static final <K, V> V m13744b(@AbstractC21186d Map<K, V> getOrPut, K k, @AbstractC21186d AbstractC19517a<? extends V> defaultValue) {
        C19563ae.m10736f(getOrPut, "$this$getOrPut");
        C19563ae.m10736f(defaultValue, "defaultValue");
        V v = getOrPut.get(k);
        if (v != null) {
            return v;
        }
        V invoke = defaultValue.invoke();
        getOrPut.put(k, invoke);
        return invoke;
    }

    @AbstractC19477f
    /* renamed from: i */
    private static final <K, V> Iterator<Map.Entry<K, V>> m13699i(@AbstractC21186d Map<? extends K, ? extends V> iterator) {
        C19563ae.m10736f(iterator, "$this$iterator");
        return (Iterator<Map.Entry<? extends K, ? extends V>>) iterator.entrySet().iterator();
    }

    @AbstractC19477f
    @AbstractC19544e(m10785a = "mutableIterator")
    /* renamed from: j */
    private static final <K, V> Iterator<Map.Entry<K, V>> m13697j(@AbstractC21186d Map<K, V> iterator) {
        C19563ae.m10736f(iterator, "$this$iterator");
        return iterator.entrySet().iterator();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC21186d
    /* renamed from: a */
    public static final <K, V, R, M extends Map<? super K, ? super R>> M m13757a(@AbstractC21186d Map<? extends K, ? extends V> mapValuesTo, @AbstractC21186d M destination, @AbstractC21186d AbstractC19518b<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        C19563ae.m10736f(mapValuesTo, "$this$mapValuesTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(transform, "transform");
        for (Object obj : mapValuesTo.entrySet()) {
            destination.put(((Map.Entry) obj).getKey(), transform.invoke(obj));
        }
        return destination;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC21186d
    /* renamed from: b */
    public static final <K, V, R, M extends Map<? super R, ? super V>> M m13742b(@AbstractC21186d Map<? extends K, ? extends V> mapKeysTo, @AbstractC21186d M destination, @AbstractC21186d AbstractC19518b<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        C19563ae.m10736f(mapKeysTo, "$this$mapKeysTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(transform, "transform");
        for (Object obj : mapKeysTo.entrySet()) {
            destination.put(transform.invoke(obj), ((Map.Entry) obj).getValue());
        }
        return destination;
    }

    /* renamed from: a */
    public static final <K, V> void m13752a(@AbstractC21186d Map<? super K, ? super V> putAll, @AbstractC21186d Pair<? extends K, ? extends V>[] pairs) {
        C19563ae.m10736f(putAll, "$this$putAll");
        C19563ae.m10736f(pairs, "pairs");
        for (Pair<? extends K, ? extends V> pair : pairs) {
            putAll.put((K) pair.component1(), (V) pair.component2());
        }
    }

    /* renamed from: a */
    public static final <K, V> void m13761a(@AbstractC21186d Map<? super K, ? super V> putAll, @AbstractC21186d Iterable<? extends Pair<? extends K, ? extends V>> pairs) {
        C19563ae.m10736f(putAll, "$this$putAll");
        C19563ae.m10736f(pairs, "pairs");
        for (Pair<? extends K, ? extends V> pair : pairs) {
            putAll.put((K) pair.component1(), (V) pair.component2());
        }
    }

    /* renamed from: a */
    public static final <K, V> void m13754a(@AbstractC21186d Map<? super K, ? super V> putAll, @AbstractC21186d AbstractC19710m<? extends Pair<? extends K, ? extends V>> pairs) {
        C19563ae.m10736f(putAll, "$this$putAll");
        C19563ae.m10736f(pairs, "pairs");
        Iterator<? extends Pair<? extends K, ? extends V>> a = pairs.mo9448a();
        while (a.hasNext()) {
            Pair<? extends K, ? extends V> next = a.next();
            putAll.put((K) next.component1(), (V) next.component2());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC21186d
    /* renamed from: c */
    public static final <K, V, R> Map<K, R> m13728c(@AbstractC21186d Map<? extends K, ? extends V> mapValues, @AbstractC21186d AbstractC19518b<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        C19563ae.m10736f(mapValues, "$this$mapValues");
        C19563ae.m10736f(transform, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C19225au.m13765a(mapValues.size()));
        for (Object obj : mapValues.entrySet()) {
            linkedHashMap.put(((Map.Entry) obj).getKey(), transform.invoke(obj));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC21186d
    /* renamed from: d */
    public static final <K, V, R> Map<R, V> m13719d(@AbstractC21186d Map<? extends K, ? extends V> mapKeys, @AbstractC21186d AbstractC19518b<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        C19563ae.m10736f(mapKeys, "$this$mapKeys");
        C19563ae.m10736f(transform, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C19225au.m13765a(mapKeys.size()));
        for (Object obj : mapKeys.entrySet()) {
            linkedHashMap.put(transform.invoke(obj), ((Map.Entry) obj).getValue());
        }
        return linkedHashMap;
    }

    @AbstractC21186d
    /* renamed from: e */
    public static final <K, V> Map<K, V> m13712e(@AbstractC21186d Map<? extends K, ? extends V> filterKeys, @AbstractC21186d AbstractC19518b<? super K, Boolean> predicate) {
        C19563ae.m10736f(filterKeys, "$this$filterKeys");
        C19563ae.m10736f(predicate, "predicate");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<? extends K, ? extends V> entry : filterKeys.entrySet()) {
            if (predicate.invoke((K) entry.getKey()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @AbstractC21186d
    /* renamed from: f */
    public static final <K, V> Map<K, V> m13707f(@AbstractC21186d Map<? extends K, ? extends V> filterValues, @AbstractC21186d AbstractC19518b<? super V, Boolean> predicate) {
        C19563ae.m10736f(filterValues, "$this$filterValues");
        C19563ae.m10736f(predicate, "predicate");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<? extends K, ? extends V> entry : filterValues.entrySet()) {
            if (predicate.invoke((V) entry.getValue()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final <K, V, M extends Map<? super K, ? super V>> M m13729c(@AbstractC21186d Map<? extends K, ? extends V> filterTo, @AbstractC21186d M destination, @AbstractC21186d AbstractC19518b<? super Map.Entry<? extends K, ? extends V>, Boolean> predicate) {
        C19563ae.m10736f(filterTo, "$this$filterTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(predicate, "predicate");
        for (Map.Entry<? extends K, ? extends V> entry : filterTo.entrySet()) {
            if (predicate.invoke(entry).booleanValue()) {
                destination.put(entry.getKey(), entry.getValue());
            }
        }
        return destination;
    }

    @AbstractC21186d
    /* renamed from: g */
    public static final <K, V> Map<K, V> m13703g(@AbstractC21186d Map<? extends K, ? extends V> filter, @AbstractC21186d AbstractC19518b<? super Map.Entry<? extends K, ? extends V>, Boolean> predicate) {
        C19563ae.m10736f(filter, "$this$filter");
        C19563ae.m10736f(predicate, "predicate");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<? extends K, ? extends V> entry : filter.entrySet()) {
            if (predicate.invoke(entry).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @AbstractC21186d
    /* renamed from: d */
    public static final <K, V, M extends Map<? super K, ? super V>> M m13720d(@AbstractC21186d Map<? extends K, ? extends V> filterNotTo, @AbstractC21186d M destination, @AbstractC21186d AbstractC19518b<? super Map.Entry<? extends K, ? extends V>, Boolean> predicate) {
        C19563ae.m10736f(filterNotTo, "$this$filterNotTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(predicate, "predicate");
        for (Map.Entry<? extends K, ? extends V> entry : filterNotTo.entrySet()) {
            if (!predicate.invoke(entry).booleanValue()) {
                destination.put(entry.getKey(), entry.getValue());
            }
        }
        return destination;
    }

    @AbstractC21186d
    /* renamed from: h */
    public static final <K, V> Map<K, V> m13700h(@AbstractC21186d Map<? extends K, ? extends V> filterNot, @AbstractC21186d AbstractC19518b<? super Map.Entry<? extends K, ? extends V>, Boolean> predicate) {
        C19563ae.m10736f(filterNot, "$this$filterNot");
        C19563ae.m10736f(predicate, "predicate");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<? extends K, ? extends V> entry : filterNot.entrySet()) {
            if (!predicate.invoke(entry).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <K, V> Map<K, V> m13764a(@AbstractC21186d Iterable<? extends Pair<? extends K, ? extends V>> toMap) {
        C19563ae.m10736f(toMap, "$this$toMap");
        if (!(toMap instanceof Collection)) {
            return C19225au.m13715e(C19225au.m13763a(toMap, new LinkedHashMap()));
        }
        Collection collection = (Collection) toMap;
        int size = collection.size();
        if (size == 0) {
            return C19225au.m13766a();
        }
        if (size != 1) {
            return C19225au.m13763a(toMap, new LinkedHashMap(C19225au.m13765a(collection.size())));
        }
        return C19225au.m13771a(toMap instanceof List ? (Pair<? extends K, ? extends V>) ((List) toMap).get(0) : toMap.iterator().next());
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <K, V, M extends Map<? super K, ? super V>> M m13763a(@AbstractC21186d Iterable<? extends Pair<? extends K, ? extends V>> toMap, @AbstractC21186d M destination) {
        C19563ae.m10736f(toMap, "$this$toMap");
        C19563ae.m10736f(destination, "destination");
        C19225au.m13761a((Map) destination, (Iterable) toMap);
        return destination;
    }

    @AbstractC21186d
    /* renamed from: f */
    public static final <K, V> Map<K, V> m13706f(@AbstractC21186d Pair<? extends K, ? extends V>[] toMap) {
        C19563ae.m10736f(toMap, "$this$toMap");
        int length = toMap.length;
        if (length == 0) {
            return C19225au.m13766a();
        }
        if (length != 1) {
            return C19225au.m13749a(toMap, new LinkedHashMap(C19225au.m13765a(toMap.length)));
        }
        return C19225au.m13771a(toMap[0]);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <K, V, M extends Map<? super K, ? super V>> M m13749a(@AbstractC21186d Pair<? extends K, ? extends V>[] toMap, @AbstractC21186d M destination) {
        C19563ae.m10736f(toMap, "$this$toMap");
        C19563ae.m10736f(destination, "destination");
        C19225au.m13752a((Map) destination, (Pair[]) toMap);
        return destination;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <K, V> Map<K, V> m13751a(@AbstractC21186d AbstractC19710m<? extends Pair<? extends K, ? extends V>> toMap) {
        C19563ae.m10736f(toMap, "$this$toMap");
        return C19225au.m13715e(C19225au.m13750a(toMap, new LinkedHashMap()));
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <K, V, M extends Map<? super K, ? super V>> M m13750a(@AbstractC21186d AbstractC19710m<? extends Pair<? extends K, ? extends V>> toMap, @AbstractC21186d M destination) {
        C19563ae.m10736f(toMap, "$this$toMap");
        C19563ae.m10736f(destination, "destination");
        C19225au.m13754a((Map) destination, (AbstractC19710m) toMap);
        return destination;
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: c */
    public static final <K, V> Map<K, V> m13734c(@AbstractC21186d Map<? extends K, ? extends V> toMap) {
        C19563ae.m10736f(toMap, "$this$toMap");
        int size = toMap.size();
        if (size == 0) {
            return C19225au.m13766a();
        }
        if (size != 1) {
            return C19225au.m13723d(toMap);
        }
        return C19225au.m13769b(toMap);
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: d */
    public static final <K, V> Map<K, V> m13723d(@AbstractC21186d Map<? extends K, ? extends V> toMutableMap) {
        C19563ae.m10736f(toMutableMap, "$this$toMutableMap");
        return new LinkedHashMap(toMutableMap);
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: a */
    public static final <K, V, M extends Map<? super K, ? super V>> M m13758a(@AbstractC21186d Map<? extends K, ? extends V> toMap, @AbstractC21186d M destination) {
        C19563ae.m10736f(toMap, "$this$toMap");
        C19563ae.m10736f(destination, "destination");
        destination.putAll(toMap);
        return destination;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <K, V> Map<K, V> m13756a(@AbstractC21186d Map<? extends K, ? extends V> plus, @AbstractC21186d Pair<? extends K, ? extends V> pair) {
        C19563ae.m10736f(plus, "$this$plus");
        C19563ae.m10736f(pair, "pair");
        if (plus.isEmpty()) {
            return C19225au.m13771a(pair);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(plus);
        linkedHashMap.put(pair.getFirst(), pair.getSecond());
        return linkedHashMap;
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final <K, V> Map<K, V> m13746b(@AbstractC21186d Map<? extends K, ? extends V> plus, @AbstractC21186d Iterable<? extends Pair<? extends K, ? extends V>> pairs) {
        C19563ae.m10736f(plus, "$this$plus");
        C19563ae.m10736f(pairs, "pairs");
        if (plus.isEmpty()) {
            return C19225au.m13764a(pairs);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(plus);
        C19225au.m13761a((Map) linkedHashMap, (Iterable) pairs);
        return linkedHashMap;
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final <K, V> Map<K, V> m13738b(@AbstractC21186d Map<? extends K, ? extends V> plus, @AbstractC21186d Pair<? extends K, ? extends V>[] pairs) {
        C19563ae.m10736f(plus, "$this$plus");
        C19563ae.m10736f(pairs, "pairs");
        if (plus.isEmpty()) {
            return C19225au.m13706f(pairs);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(plus);
        C19225au.m13752a((Map) linkedHashMap, (Pair[]) pairs);
        return linkedHashMap;
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final <K, V> Map<K, V> m13740b(@AbstractC21186d Map<? extends K, ? extends V> plus, @AbstractC21186d AbstractC19710m<? extends Pair<? extends K, ? extends V>> pairs) {
        C19563ae.m10736f(plus, "$this$plus");
        C19563ae.m10736f(pairs, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(plus);
        C19225au.m13754a((Map) linkedHashMap, (AbstractC19710m) pairs);
        return C19225au.m13715e(linkedHashMap);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final <K, V> Map<K, V> m13743b(@AbstractC21186d Map<? extends K, ? extends V> plus, @AbstractC21186d Map<? extends K, ? extends V> map) {
        C19563ae.m10736f(plus, "$this$plus");
        C19563ae.m10736f(map, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(plus);
        linkedHashMap.putAll(map);
        return linkedHashMap;
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final <K, V> void m13741b(@AbstractC21186d Map<? super K, ? super V> plusAssign, Pair<? extends K, ? extends V> pair) {
        C19563ae.m10736f(plusAssign, "$this$plusAssign");
        plusAssign.put((K) pair.getFirst(), (V) pair.getSecond());
    }

    @AbstractC19477f
    /* renamed from: d */
    private static final <K, V> void m13722d(@AbstractC21186d Map<? super K, ? super V> plusAssign, Iterable<? extends Pair<? extends K, ? extends V>> iterable) {
        C19563ae.m10736f(plusAssign, "$this$plusAssign");
        C19225au.m13761a((Map) plusAssign, (Iterable) iterable);
    }

    @AbstractC19477f
    /* renamed from: c */
    private static final <K, V> void m13726c(@AbstractC21186d Map<? super K, ? super V> plusAssign, Pair<? extends K, ? extends V>[] pairArr) {
        C19563ae.m10736f(plusAssign, "$this$plusAssign");
        C19225au.m13752a((Map) plusAssign, (Pair[]) pairArr);
    }

    @AbstractC19477f
    /* renamed from: d */
    private static final <K, V> void m13718d(@AbstractC21186d Map<? super K, ? super V> plusAssign, AbstractC19710m<? extends Pair<? extends K, ? extends V>> mVar) {
        C19563ae.m10736f(plusAssign, "$this$plusAssign");
        C19225au.m13754a((Map) plusAssign, (AbstractC19710m) mVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC19477f
    /* renamed from: c */
    private static final <K, V> void m13730c(@AbstractC21186d Map<? super K, ? super V> plusAssign, Map<K, ? extends V> map) {
        C19563ae.m10736f(plusAssign, "$this$plusAssign");
        plusAssign.putAll(map);
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: c */
    public static final <K, V> Map<K, V> m13732c(@AbstractC21186d Map<? extends K, ? extends V> minus, K k) {
        C19563ae.m10736f(minus, "$this$minus");
        Map d = C19225au.m13723d(minus);
        d.remove(k);
        return C19225au.m13715e(d);
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: c */
    public static final <K, V> Map<K, V> m13733c(@AbstractC21186d Map<? extends K, ? extends V> minus, @AbstractC21186d Iterable<? extends K> keys) {
        C19563ae.m10736f(minus, "$this$minus");
        C19563ae.m10736f(keys, "keys");
        Map d = C19225au.m13723d(minus);
        C19309u.m14037b((Collection) d.keySet(), (Iterable) keys);
        return C19225au.m13715e(d);
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: a */
    public static final <K, V> Map<K, V> m13753a(@AbstractC21186d Map<? extends K, ? extends V> minus, @AbstractC21186d K[] keys) {
        C19563ae.m10736f(minus, "$this$minus");
        C19563ae.m10736f(keys, "keys");
        Map d = C19225au.m13723d(minus);
        C19309u.m14033b((Collection) d.keySet(), (Object[]) keys);
        return C19225au.m13715e(d);
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: c */
    public static final <K, V> Map<K, V> m13727c(@AbstractC21186d Map<? extends K, ? extends V> minus, @AbstractC21186d AbstractC19710m<? extends K> keys) {
        C19563ae.m10736f(minus, "$this$minus");
        C19563ae.m10736f(keys, "keys");
        Map d = C19225au.m13723d(minus);
        C19309u.m14034b((Collection) d.keySet(), (AbstractC19710m) keys);
        return C19225au.m13715e(d);
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC19477f
    /* renamed from: i */
    private static final <K, V> void m13698i(@AbstractC21186d Map<K, V> minusAssign, K k) {
        C19563ae.m10736f(minusAssign, "$this$minusAssign");
        minusAssign.remove(k);
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC19477f
    /* renamed from: e */
    private static final <K, V> void m13714e(@AbstractC21186d Map<K, V> minusAssign, Iterable<? extends K> iterable) {
        C19563ae.m10736f(minusAssign, "$this$minusAssign");
        C19309u.m14037b((Collection) minusAssign.keySet(), (Iterable) iterable);
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC19477f
    /* renamed from: b */
    private static final <K, V> void m13739b(@AbstractC21186d Map<K, V> minusAssign, K[] kArr) {
        C19563ae.m10736f(minusAssign, "$this$minusAssign");
        C19309u.m14033b((Collection) minusAssign.keySet(), (Object[]) kArr);
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC19477f
    /* renamed from: e */
    private static final <K, V> void m13711e(@AbstractC21186d Map<K, V> minusAssign, AbstractC19710m<? extends K> mVar) {
        C19563ae.m10736f(minusAssign, "$this$minusAssign");
        C19309u.m14034b((Collection) minusAssign.keySet(), (AbstractC19710m) mVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC21186d
    /* renamed from: e */
    public static final <K, V> Map<K, V> m13715e(@AbstractC21186d Map<K, ? extends V> optimizeReadOnlyMap) {
        C19563ae.m10736f(optimizeReadOnlyMap, "$this$optimizeReadOnlyMap");
        int size = optimizeReadOnlyMap.size();
        if (size != 0) {
            return size != 1 ? optimizeReadOnlyMap : C19225au.m13769b(optimizeReadOnlyMap);
        }
        return C19225au.m13766a();
    }
}
