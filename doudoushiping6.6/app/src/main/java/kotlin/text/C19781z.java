package kotlin.text;

import android.support.p014f.C0460a;
import com.one.cucumber.constants.C8903d;
import io.reactivex.annotations.AbstractC17760g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.C19159ao;
import kotlin.C19193bi;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.collections.AbstractC19213ai;
import kotlin.collections.C19217am;
import kotlin.collections.C19218an;
import kotlin.collections.C19225au;
import kotlin.collections.C19238bf;
import kotlin.collections.C19243bk;
import kotlin.collections.C19309u;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.jvm.p509a.AbstractC19529m;
import kotlin.jvm.p509a.AbstractC19533q;
import kotlin.p505i.C19445i;
import kotlin.p505i.C19448k;
import kotlin.p505i.C19455o;
import kotlin.random.AbstractC19648e;
import kotlin.sequences.AbstractC19710m;
import kotlin.sequences.C19713p;
import org.eclipse.jetty.http.C20551j;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000Ü\u0001\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u001f\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u000f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a!\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0002\u001a!\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a\u0010\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b*\u00020\u0002\u001a\u0010\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n*\u00020\u0002\u001aE\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e0\f\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e*\u00020\u00022\u001e\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e0\u00100\u0004H\u0086\b\u001a3\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u00020\u00050\f\"\u0004\b\u0000\u0010\r*\u00020\u00022\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\r0\u0004H\u0086\b\u001aM\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e0\f\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e*\u00020\u00022\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\r0\u00042\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u000e0\u0004H\u0086\b\u001aN\u0010\u0014\u001a\u0002H\u0015\"\u0004\b\u0000\u0010\r\"\u0018\b\u0001\u0010\u0015*\u0012\u0012\u0006\b\u0000\u0012\u0002H\r\u0012\u0006\b\u0000\u0012\u00020\u00050\u0016*\u00020\u00022\u0006\u0010\u0017\u001a\u0002H\u00152\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\r0\u0004H\u0086\b¢\u0006\u0002\u0010\u0018\u001ah\u0010\u0014\u001a\u0002H\u0015\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0018\b\u0002\u0010\u0015*\u0012\u0012\u0006\b\u0000\u0012\u0002H\r\u0012\u0006\b\u0000\u0012\u0002H\u000e0\u0016*\u00020\u00022\u0006\u0010\u0017\u001a\u0002H\u00152\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\r0\u00042\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u000e0\u0004H\u0086\b¢\u0006\u0002\u0010\u0019\u001a`\u0010\u001a\u001a\u0002H\u0015\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0018\b\u0002\u0010\u0015*\u0012\u0012\u0006\b\u0000\u0012\u0002H\r\u0012\u0006\b\u0000\u0012\u0002H\u000e0\u0016*\u00020\u00022\u0006\u0010\u0017\u001a\u0002H\u00152\u001e\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e0\u00100\u0004H\u0086\b¢\u0006\u0002\u0010\u0018\u001a3\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u000e0\f\"\u0004\b\u0000\u0010\u000e*\u00020\u00022\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u000e0\u0004H\u0087\b\u001aN\u0010\u001d\u001a\u0002H\u0015\"\u0004\b\u0000\u0010\u000e\"\u0018\b\u0001\u0010\u0015*\u0012\u0012\u0006\b\u0000\u0012\u00020\u0005\u0012\u0006\b\u0000\u0012\u0002H\u000e0\u0016*\u00020\u00022\u0006\u0010\u0017\u001a\u0002H\u00152\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u000e0\u0004H\u0087\b¢\u0006\u0002\u0010\u0018\u001a\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f*\u00020\u00022\u0006\u0010!\u001a\u00020\"H\u0007\u001a4\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H#0\u001f\"\u0004\b\u0000\u0010#*\u00020\u00022\u0006\u0010!\u001a\u00020\"2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H#0\u0004H\u0007\u001a\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020 0\n*\u00020\u00022\u0006\u0010!\u001a\u00020\"H\u0007\u001a4\u0010$\u001a\b\u0012\u0004\u0012\u0002H#0\n\"\u0004\b\u0000\u0010#*\u00020\u00022\u0006\u0010!\u001a\u00020\"2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H#0\u0004H\u0007\u001a\r\u0010%\u001a\u00020\"*\u00020\u0002H\u0087\b\u001a!\u0010%\u001a\u00020\"*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a\u0012\u0010&\u001a\u00020\u0002*\u00020\u00022\u0006\u0010'\u001a\u00020\"\u001a\u0012\u0010&\u001a\u00020 *\u00020 2\u0006\u0010'\u001a\u00020\"\u001a\u0012\u0010(\u001a\u00020\u0002*\u00020\u00022\u0006\u0010'\u001a\u00020\"\u001a\u0012\u0010(\u001a\u00020 *\u00020 2\u0006\u0010'\u001a\u00020\"\u001a!\u0010)\u001a\u00020\u0002*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a!\u0010)\u001a\u00020 *\u00020 2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a!\u0010*\u001a\u00020\u0002*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a!\u0010*\u001a\u00020 *\u00020 2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a)\u0010+\u001a\u00020\u0005*\u00020\u00022\u0006\u0010,\u001a\u00020\"2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00050\u0004H\u0087\b\u001a\u001c\u0010.\u001a\u0004\u0018\u00010\u0005*\u00020\u00022\u0006\u0010,\u001a\u00020\"H\u0087\b¢\u0006\u0002\u0010/\u001a!\u00100\u001a\u00020\u0002*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a!\u00100\u001a\u00020 *\u00020 2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a6\u00101\u001a\u00020\u0002*\u00020\u00022'\u0010\u0003\u001a#\u0012\u0013\u0012\u00110\"¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000102H\u0086\b\u001a6\u00101\u001a\u00020 *\u00020 2'\u0010\u0003\u001a#\u0012\u0013\u0012\u00110\"¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000102H\u0086\b\u001aQ\u00105\u001a\u0002H6\"\f\b\u0000\u00106*\u000607j\u0002`8*\u00020\u00022\u0006\u0010\u0017\u001a\u0002H62'\u0010\u0003\u001a#\u0012\u0013\u0012\u00110\"¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000102H\u0086\b¢\u0006\u0002\u00109\u001a!\u0010:\u001a\u00020\u0002*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a!\u0010:\u001a\u00020 *\u00020 2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a<\u0010;\u001a\u0002H6\"\f\b\u0000\u00106*\u000607j\u0002`8*\u00020\u00022\u0006\u0010\u0017\u001a\u0002H62\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b¢\u0006\u0002\u0010<\u001a<\u0010=\u001a\u0002H6\"\f\b\u0000\u00106*\u000607j\u0002`8*\u00020\u00022\u0006\u0010\u0017\u001a\u0002H62\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b¢\u0006\u0002\u0010<\u001a(\u0010>\u001a\u0004\u0018\u00010\u0005*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0087\b¢\u0006\u0002\u0010?\u001a(\u0010@\u001a\u0004\u0018\u00010\u0005*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0087\b¢\u0006\u0002\u0010?\u001a\n\u0010A\u001a\u00020\u0005*\u00020\u0002\u001a!\u0010A\u001a\u00020\u0005*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a\u0011\u0010B\u001a\u0004\u0018\u00010\u0005*\u00020\u0002¢\u0006\u0002\u0010C\u001a(\u0010B\u001a\u0004\u0018\u00010\u0005*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b¢\u0006\u0002\u0010?\u001a3\u0010D\u001a\b\u0012\u0004\u0012\u0002H#0\u001f\"\u0004\b\u0000\u0010#*\u00020\u00022\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u0002H#0\b0\u0004H\u0086\b\u001aL\u0010E\u001a\u0002H6\"\u0004\b\u0000\u0010#\"\u0010\b\u0001\u00106*\n\u0012\u0006\b\u0000\u0012\u0002H#0F*\u00020\u00022\u0006\u0010\u0017\u001a\u0002H62\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u0002H#0\b0\u0004H\u0086\b¢\u0006\u0002\u0010G\u001aI\u0010H\u001a\u0002H#\"\u0004\b\u0000\u0010#*\u00020\u00022\u0006\u0010I\u001a\u0002H#2'\u0010J\u001a#\u0012\u0013\u0012\u0011H#¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(K\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H#02H\u0086\b¢\u0006\u0002\u0010L\u001a^\u0010M\u001a\u0002H#\"\u0004\b\u0000\u0010#*\u00020\u00022\u0006\u0010I\u001a\u0002H#2<\u0010J\u001a8\u0012\u0013\u0012\u00110\"¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(,\u0012\u0013\u0012\u0011H#¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(K\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H#0NH\u0086\b¢\u0006\u0002\u0010O\u001aI\u0010P\u001a\u0002H#\"\u0004\b\u0000\u0010#*\u00020\u00022\u0006\u0010I\u001a\u0002H#2'\u0010J\u001a#\u0012\u0004\u0012\u00020\u0005\u0012\u0013\u0012\u0011H#¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(K\u0012\u0004\u0012\u0002H#02H\u0086\b¢\u0006\u0002\u0010L\u001a^\u0010Q\u001a\u0002H#\"\u0004\b\u0000\u0010#*\u00020\u00022\u0006\u0010I\u001a\u0002H#2<\u0010J\u001a8\u0012\u0013\u0012\u00110\"¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u0005\u0012\u0013\u0012\u0011H#¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(K\u0012\u0004\u0012\u0002H#0NH\u0086\b¢\u0006\u0002\u0010O\u001a!\u0010R\u001a\u00020S*\u00020\u00022\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020S0\u0004H\u0086\b\u001a6\u0010U\u001a\u00020S*\u00020\u00022'\u0010T\u001a#\u0012\u0013\u0012\u00110\"¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020S02H\u0086\b\u001a)\u0010V\u001a\u00020\u0005*\u00020\u00022\u0006\u0010,\u001a\u00020\"2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00050\u0004H\u0087\b\u001a\u0019\u0010W\u001a\u0004\u0018\u00010\u0005*\u00020\u00022\u0006\u0010,\u001a\u00020\"¢\u0006\u0002\u0010/\u001a9\u0010X\u001a\u0014\u0012\u0004\u0012\u0002H\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u001f0\f\"\u0004\b\u0000\u0010\r*\u00020\u00022\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\r0\u0004H\u0086\b\u001aS\u0010X\u001a\u0014\u0012\u0004\u0012\u0002H\r\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000e0\u001f0\f\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e*\u00020\u00022\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\r0\u00042\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u000e0\u0004H\u0086\b\u001aR\u0010Y\u001a\u0002H\u0015\"\u0004\b\u0000\u0010\r\"\u001c\b\u0001\u0010\u0015*\u0016\u0012\u0006\b\u0000\u0012\u0002H\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050Z0\u0016*\u00020\u00022\u0006\u0010\u0017\u001a\u0002H\u00152\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\r0\u0004H\u0086\b¢\u0006\u0002\u0010\u0018\u001al\u0010Y\u001a\u0002H\u0015\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u001c\b\u0002\u0010\u0015*\u0016\u0012\u0006\b\u0000\u0012\u0002H\r\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000e0Z0\u0016*\u00020\u00022\u0006\u0010\u0017\u001a\u0002H\u00152\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\r0\u00042\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u000e0\u0004H\u0086\b¢\u0006\u0002\u0010\u0019\u001a5\u0010[\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\r0\\\"\u0004\b\u0000\u0010\r*\u00020\u00022\u0014\b\u0004\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\r0\u0004H\u0087\b\u001a!\u0010]\u001a\u00020\"*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a!\u0010^\u001a\u00020\"*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a\n\u0010_\u001a\u00020\u0005*\u00020\u0002\u001a!\u0010_\u001a\u00020\u0005*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a\u0011\u0010`\u001a\u0004\u0018\u00010\u0005*\u00020\u0002¢\u0006\u0002\u0010C\u001a(\u0010`\u001a\u0004\u0018\u00010\u0005*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b¢\u0006\u0002\u0010?\u001a-\u0010a\u001a\b\u0012\u0004\u0012\u0002H#0\u001f\"\u0004\b\u0000\u0010#*\u00020\u00022\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H#0\u0004H\u0086\b\u001aB\u0010b\u001a\b\u0012\u0004\u0012\u0002H#0\u001f\"\u0004\b\u0000\u0010#*\u00020\u00022'\u0010\u000f\u001a#\u0012\u0013\u0012\u00110\"¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H#02H\u0086\b\u001aH\u0010c\u001a\b\u0012\u0004\u0012\u0002H#0\u001f\"\b\b\u0000\u0010#*\u00020d*\u00020\u00022)\u0010\u000f\u001a%\u0012\u0013\u0012\u00110\"¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u0001H#02H\u0086\b\u001aa\u0010e\u001a\u0002H6\"\b\b\u0000\u0010#*\u00020d\"\u0010\b\u0001\u00106*\n\u0012\u0006\b\u0000\u0012\u0002H#0F*\u00020\u00022\u0006\u0010\u0017\u001a\u0002H62)\u0010\u000f\u001a%\u0012\u0013\u0012\u00110\"¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u0001H#02H\u0086\b¢\u0006\u0002\u0010f\u001a[\u0010g\u001a\u0002H6\"\u0004\b\u0000\u0010#\"\u0010\b\u0001\u00106*\n\u0012\u0006\b\u0000\u0012\u0002H#0F*\u00020\u00022\u0006\u0010\u0017\u001a\u0002H62'\u0010\u000f\u001a#\u0012\u0013\u0012\u00110\"¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H#02H\u0086\b¢\u0006\u0002\u0010f\u001a3\u0010h\u001a\b\u0012\u0004\u0012\u0002H#0\u001f\"\b\b\u0000\u0010#*\u00020d*\u00020\u00022\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u0001H#0\u0004H\u0086\b\u001aL\u0010i\u001a\u0002H6\"\b\b\u0000\u0010#*\u00020d\"\u0010\b\u0001\u00106*\n\u0012\u0006\b\u0000\u0012\u0002H#0F*\u00020\u00022\u0006\u0010\u0017\u001a\u0002H62\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u0001H#0\u0004H\u0086\b¢\u0006\u0002\u0010G\u001aF\u0010j\u001a\u0002H6\"\u0004\b\u0000\u0010#\"\u0010\b\u0001\u00106*\n\u0012\u0006\b\u0000\u0012\u0002H#0F*\u00020\u00022\u0006\u0010\u0017\u001a\u0002H62\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H#0\u0004H\u0086\b¢\u0006\u0002\u0010G\u001a\u0011\u0010k\u001a\u0004\u0018\u00010\u0005*\u00020\u0002¢\u0006\u0002\u0010C\u001a8\u0010l\u001a\u0004\u0018\u00010\u0005\"\u000e\b\u0000\u0010#*\b\u0012\u0004\u0012\u0002H#0m*\u00020\u00022\u0012\u0010n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H#0\u0004H\u0086\b¢\u0006\u0002\u0010?\u001a-\u0010o\u001a\u0004\u0018\u00010\u0005*\u00020\u00022\u001a\u0010p\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u00050qj\n\u0012\u0006\b\u0000\u0012\u00020\u0005`r¢\u0006\u0002\u0010s\u001a\u0011\u0010t\u001a\u0004\u0018\u00010\u0005*\u00020\u0002¢\u0006\u0002\u0010C\u001a8\u0010u\u001a\u0004\u0018\u00010\u0005\"\u000e\b\u0000\u0010#*\b\u0012\u0004\u0012\u0002H#0m*\u00020\u00022\u0012\u0010n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H#0\u0004H\u0086\b¢\u0006\u0002\u0010?\u001a-\u0010v\u001a\u0004\u0018\u00010\u0005*\u00020\u00022\u001a\u0010p\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u00050qj\n\u0012\u0006\b\u0000\u0012\u00020\u0005`r¢\u0006\u0002\u0010s\u001a\n\u0010w\u001a\u00020\u0001*\u00020\u0002\u001a!\u0010w\u001a\u00020\u0001*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a0\u0010x\u001a\u0002Hy\"\b\b\u0000\u0010y*\u00020\u0002*\u0002Hy2\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020S0\u0004H\u0087\b¢\u0006\u0002\u0010z\u001a-\u0010{\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0010*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a-\u0010{\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u0010*\u00020 2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a\r\u0010|\u001a\u00020\u0005*\u00020\u0002H\u0087\b\u001a\u0014\u0010|\u001a\u00020\u0005*\u00020\u00022\u0006\u0010|\u001a\u00020}H\u0007\u001a6\u0010~\u001a\u00020\u0005*\u00020\u00022'\u0010J\u001a#\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(K\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000502H\u0086\b\u001aK\u0010\u007f\u001a\u00020\u0005*\u00020\u00022<\u0010J\u001a8\u0012\u0013\u0012\u00110\"¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(,\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(K\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050NH\u0086\b\u001a7\u0010\u0080\u0001\u001a\u00020\u0005*\u00020\u00022'\u0010J\u001a#\u0012\u0004\u0012\u00020\u0005\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(K\u0012\u0004\u0012\u00020\u000502H\u0086\b\u001aL\u0010\u0081\u0001\u001a\u00020\u0005*\u00020\u00022<\u0010J\u001a8\u0012\u0013\u0012\u00110\"¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u0005\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(K\u0012\u0004\u0012\u00020\u00050NH\u0086\b\u001a\u000b\u0010\u0082\u0001\u001a\u00020\u0002*\u00020\u0002\u001a\u000e\u0010\u0082\u0001\u001a\u00020 *\u00020 H\u0087\b\u001a\u000b\u0010\u0083\u0001\u001a\u00020\u0005*\u00020\u0002\u001a\"\u0010\u0083\u0001\u001a\u00020\u0005*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a\u0012\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0005*\u00020\u0002¢\u0006\u0002\u0010C\u001a)\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0005*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b¢\u0006\u0002\u0010?\u001a\u001a\u0010\u0085\u0001\u001a\u00020\u0002*\u00020\u00022\r\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\"0\b\u001a\u0015\u0010\u0085\u0001\u001a\u00020\u0002*\u00020\u00022\b\u0010\u0086\u0001\u001a\u00030\u0087\u0001\u001a\u001d\u0010\u0085\u0001\u001a\u00020 *\u00020 2\r\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\"0\bH\u0087\b\u001a\u0015\u0010\u0085\u0001\u001a\u00020 *\u00020 2\b\u0010\u0086\u0001\u001a\u00030\u0087\u0001\u001a\"\u0010\u0088\u0001\u001a\u00020\"*\u00020\u00022\u0012\u0010n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\"0\u0004H\u0086\b\u001a$\u0010\u0089\u0001\u001a\u00030\u008a\u0001*\u00020\u00022\u0013\u0010n\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0012\u0005\u0012\u00030\u008a\u00010\u0004H\u0086\b\u001a\u0013\u0010\u008b\u0001\u001a\u00020\u0002*\u00020\u00022\u0006\u0010'\u001a\u00020\"\u001a\u0013\u0010\u008b\u0001\u001a\u00020 *\u00020 2\u0006\u0010'\u001a\u00020\"\u001a\u0013\u0010\u008c\u0001\u001a\u00020\u0002*\u00020\u00022\u0006\u0010'\u001a\u00020\"\u001a\u0013\u0010\u008c\u0001\u001a\u00020 *\u00020 2\u0006\u0010'\u001a\u00020\"\u001a\"\u0010\u008d\u0001\u001a\u00020\u0002*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a\"\u0010\u008d\u0001\u001a\u00020 *\u00020 2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a\"\u0010\u008e\u0001\u001a\u00020\u0002*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a\"\u0010\u008e\u0001\u001a\u00020 *\u00020 2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a+\u0010\u008f\u0001\u001a\u0002H6\"\u0010\b\u0000\u00106*\n\u0012\u0006\b\u0000\u0012\u00020\u00050F*\u00020\u00022\u0006\u0010\u0017\u001a\u0002H6¢\u0006\u0003\u0010\u0090\u0001\u001a\u001d\u0010\u0091\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u00050\u0092\u0001j\t\u0012\u0004\u0012\u00020\u0005`\u0093\u0001*\u00020\u0002\u001a\u0011\u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u001f*\u00020\u0002\u001a\u0011\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050Z*\u00020\u0002\u001a\u0012\u0010\u0096\u0001\u001a\t\u0012\u0004\u0012\u00020\u00050\u0097\u0001*\u00020\u0002\u001a1\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020 0\u001f*\u00020\u00022\u0006\u0010!\u001a\u00020\"2\t\b\u0002\u0010\u0099\u0001\u001a\u00020\"2\t\b\u0002\u0010\u009a\u0001\u001a\u00020\u0001H\u0007\u001aK\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u0002H#0\u001f\"\u0004\b\u0000\u0010#*\u00020\u00022\u0006\u0010!\u001a\u00020\"2\t\b\u0002\u0010\u0099\u0001\u001a\u00020\"2\t\b\u0002\u0010\u009a\u0001\u001a\u00020\u00012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H#0\u0004H\u0007\u001a1\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020 0\n*\u00020\u00022\u0006\u0010!\u001a\u00020\"2\t\b\u0002\u0010\u0099\u0001\u001a\u00020\"2\t\b\u0002\u0010\u009a\u0001\u001a\u00020\u0001H\u0007\u001aK\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u0002H#0\n\"\u0004\b\u0000\u0010#*\u00020\u00022\u0006\u0010!\u001a\u00020\"2\t\b\u0002\u0010\u0099\u0001\u001a\u00020\"2\t\b\u0002\u0010\u009a\u0001\u001a\u00020\u00012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H#0\u0004H\u0007\u001a\u0018\u0010\u009c\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00050\u009d\u00010\b*\u00020\u0002\u001a)\u0010\u009e\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00100\u001f*\u00020\u00022\u0007\u0010\u009f\u0001\u001a\u00020\u0002H\u0086\u0004\u001a]\u0010\u009e\u0001\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u001f\"\u0004\b\u0000\u0010\u000e*\u00020\u00022\u0007\u0010\u009f\u0001\u001a\u00020\u000228\u0010\u000f\u001a4\u0012\u0014\u0012\u00120\u0005¢\u0006\r\b3\u0012\t\b4\u0012\u0005\b\b( \u0001\u0012\u0014\u0012\u00120\u0005¢\u0006\r\b3\u0012\t\b4\u0012\u0005\b\b(¡\u0001\u0012\u0004\u0012\u0002H\u000e02H\u0086\b\u001a\u001f\u0010¢\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00100\u001f*\u00020\u0002H\u0007\u001aT\u0010¢\u0001\u001a\b\u0012\u0004\u0012\u0002H#0\u001f\"\u0004\b\u0000\u0010#*\u00020\u000228\u0010\u000f\u001a4\u0012\u0014\u0012\u00120\u0005¢\u0006\r\b3\u0012\t\b4\u0012\u0005\b\b( \u0001\u0012\u0014\u0012\u00120\u0005¢\u0006\r\b3\u0012\t\b4\u0012\u0005\b\b(¡\u0001\u0012\u0004\u0012\u0002H#02H\u0087\b¨\u0006£\u0001"}, m10020e = {"all", "", "", "predicate", "Lkotlin/Function1;", "", "any", "asIterable", "", "asSequence", "Lkotlin/sequences/Sequence;", "associate", "", "K", C0460a.f1906el, "transform", "Lkotlin/Pair;", "associateBy", "keySelector", "valueTransform", "associateByTo", "M", "", "destination", "(Ljava/lang/CharSequence;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)Ljava/util/Map;", "(Ljava/lang/CharSequence;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/util/Map;", "associateTo", "associateWith", "valueSelector", "associateWithTo", C20551j.f63427b, "", "", "size", "", "R", "chunkedSequence", "count", "drop", "n", "dropLast", "dropLastWhile", "dropWhile", "elementAtOrElse", C8903d.f28972f, "defaultValue", "elementAtOrNull", "(Ljava/lang/CharSequence;I)Ljava/lang/Character;", "filter", "filterIndexed", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "filterIndexedTo", "C", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "(Ljava/lang/CharSequence;Ljava/lang/Appendable;Lkotlin/jvm/functions/Function2;)Ljava/lang/Appendable;", "filterNot", "filterNotTo", "(Ljava/lang/CharSequence;Ljava/lang/Appendable;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable;", "filterTo", "find", "(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Character;", "findLast", "first", "firstOrNull", "(Ljava/lang/CharSequence;)Ljava/lang/Character;", "flatMap", "flatMapTo", "", "(Ljava/lang/CharSequence;Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;", "fold", "initial", "operation", "acc", "(Ljava/lang/CharSequence;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "foldIndexed", "Lkotlin/Function3;", "(Ljava/lang/CharSequence;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "foldRight", "foldRightIndexed", "forEach", "", "action", "forEachIndexed", "getOrElse", "getOrNull", "groupBy", "groupByTo", "", "groupingBy", "Lkotlin/collections/Grouping;", "indexOfFirst", "indexOfLast", "last", "lastOrNull", "map", "mapIndexed", "mapIndexedNotNull", "", "mapIndexedNotNullTo", "(Ljava/lang/CharSequence;Ljava/util/Collection;Lkotlin/jvm/functions/Function2;)Ljava/util/Collection;", "mapIndexedTo", "mapNotNull", "mapNotNullTo", "mapTo", "max", "maxBy", "", "selector", "maxWith", "comparator", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "(Ljava/lang/CharSequence;Ljava/util/Comparator;)Ljava/lang/Character;", "min", "minBy", "minWith", AbstractC17760g.f56392a, "onEach", C0460a.f1900ef, "(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/CharSequence;", "partition", "random", "Lkotlin/random/Random;", "reduce", "reduceIndexed", "reduceRight", "reduceRightIndexed", "reversed", "single", "singleOrNull", "slice", "indices", "Lkotlin/ranges/IntRange;", "sumBy", "sumByDouble", "", "take", "takeLast", "takeLastWhile", "takeWhile", "toCollection", "(Ljava/lang/CharSequence;Ljava/util/Collection;)Ljava/util/Collection;", "toHashSet", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "toList", "toMutableList", "toSet", "", "windowed", "step", "partialWindows", "windowedSequence", "withIndex", "Lkotlin/collections/IndexedValue;", "zip", "other", "a", "b", "zipWithNext", "kotlin-stdlib"}, m10019f = "kotlin/text/StringsKt", m10017h = 1)
/* renamed from: kotlin.text.z */
/* loaded from: classes.dex */
class C19781z extends C19780y {

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0011\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010(\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¨\u0006\u0004¸\u0006\u0000"}, m10020e = {"kotlin/collections/CollectionsKt__IterablesKt$Iterable$1", "", "iterator", "", "kotlin-stdlib"})
    /* renamed from: kotlin.text.z$a */
    /* loaded from: classes.dex */
    public static final class C19782a implements Iterable<Character>, AbstractC19550a {

        /* renamed from: a */
        final /* synthetic */ CharSequence f60410a;

        public C19782a(CharSequence charSequence) {
            this.f60410a = charSequence;
        }

        @Override // java.lang.Iterable
        @AbstractC21186d
        public Iterator<Character> iterator() {
            return C19769o.m9597e(this.f60410a);
        }
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¨\u0006\u0004¸\u0006\u0000"}, m10020e = {"kotlin/sequences/SequencesKt__SequencesKt$Sequence$1", "Lkotlin/sequences/Sequence;", "iterator", "", "kotlin-stdlib"})
    /* renamed from: kotlin.text.z$b */
    /* loaded from: classes.dex */
    public static final class C19783b implements AbstractC19710m<Character> {

        /* renamed from: a */
        final /* synthetic */ CharSequence f60411a;

        public C19783b(CharSequence charSequence) {
            this.f60411a = charSequence;
        }

        @Override // kotlin.sequences.AbstractC19710m
        @AbstractC21186d
        /* renamed from: a */
        public Iterator<Character> mo9448a() {
            return C19769o.m9597e(this.f60411a);
        }
    }

    @AbstractC19477f
    /* renamed from: c */
    private static final char m9518c(@AbstractC21186d CharSequence charSequence, int i, AbstractC19518b<? super Integer, Character> bVar) {
        return (i < 0 || i > C19769o.m9591g(charSequence)) ? bVar.invoke(Integer.valueOf(i)).charValue() : charSequence.charAt(i);
    }

    @AbstractC19477f
    /* renamed from: j */
    private static final Character m9484j(@AbstractC21186d CharSequence charSequence, int i) {
        return C19769o.m9519c(charSequence, i);
    }

    /* renamed from: k */
    public static final char m9481k(@AbstractC21186d CharSequence first) {
        C19563ae.m10736f(first, "$this$first");
        if (!(first.length() == 0)) {
            return first.charAt(0);
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    /* renamed from: d */
    public static final char m9509d(@AbstractC21186d CharSequence first, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(first, "$this$first");
        C19563ae.m10736f(predicate, "predicate");
        for (int i = 0; i < first.length(); i++) {
            char charAt = first.charAt(i);
            if (predicate.invoke(Character.valueOf(charAt)).booleanValue()) {
                return charAt;
            }
        }
        throw new NoSuchElementException("Char sequence contains no character matching the predicate.");
    }

    @AbstractC21187e
    /* renamed from: l */
    public static final Character m9479l(@AbstractC21186d CharSequence firstOrNull) {
        C19563ae.m10736f(firstOrNull, "$this$firstOrNull");
        if (firstOrNull.length() == 0) {
            return null;
        }
        return Character.valueOf(firstOrNull.charAt(0));
    }

    @AbstractC21187e
    /* renamed from: e */
    public static final Character m9505e(@AbstractC21186d CharSequence firstOrNull, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(firstOrNull, "$this$firstOrNull");
        C19563ae.m10736f(predicate, "predicate");
        for (int i = 0; i < firstOrNull.length(); i++) {
            char charAt = firstOrNull.charAt(i);
            if (predicate.invoke(Character.valueOf(charAt)).booleanValue()) {
                return Character.valueOf(charAt);
            }
        }
        return null;
    }

    @AbstractC19477f
    /* renamed from: d */
    private static final char m9513d(@AbstractC21186d CharSequence charSequence, int i, AbstractC19518b<? super Integer, Character> bVar) {
        return (i < 0 || i > C19769o.m9591g(charSequence)) ? bVar.invoke(Integer.valueOf(i)).charValue() : charSequence.charAt(i);
    }

    @AbstractC21187e
    /* renamed from: c */
    public static final Character m9519c(@AbstractC21186d CharSequence getOrNull, int i) {
        C19563ae.m10736f(getOrNull, "$this$getOrNull");
        if (i < 0 || i > C19769o.m9591g(getOrNull)) {
            return null;
        }
        return Character.valueOf(getOrNull.charAt(i));
    }

    /* renamed from: f */
    public static final int m9501f(@AbstractC21186d CharSequence indexOfFirst, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(indexOfFirst, "$this$indexOfFirst");
        C19563ae.m10736f(predicate, "predicate");
        int length = indexOfFirst.length();
        for (int i = 0; i < length; i++) {
            if (predicate.invoke(Character.valueOf(indexOfFirst.charAt(i))).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: g */
    public static final int m9496g(@AbstractC21186d CharSequence indexOfLast, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(indexOfLast, "$this$indexOfLast");
        C19563ae.m10736f(predicate, "predicate");
        for (int length = indexOfLast.length() - 1; length >= 0; length--) {
            if (predicate.invoke(Character.valueOf(indexOfLast.charAt(length))).booleanValue()) {
                return length;
            }
        }
        return -1;
    }

    /* renamed from: m */
    public static final char m9477m(@AbstractC21186d CharSequence last) {
        C19563ae.m10736f(last, "$this$last");
        if (!(last.length() == 0)) {
            return last.charAt(C19769o.m9591g(last));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    /* renamed from: h */
    public static final char m9491h(@AbstractC21186d CharSequence last, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        char charAt;
        C19563ae.m10736f(last, "$this$last");
        C19563ae.m10736f(predicate, "predicate");
        int length = last.length();
        do {
            length--;
            if (length >= 0) {
                charAt = last.charAt(length);
            } else {
                throw new NoSuchElementException("Char sequence contains no character matching the predicate.");
            }
        } while (!predicate.invoke(Character.valueOf(charAt)).booleanValue());
        return charAt;
    }

    @AbstractC21187e
    /* renamed from: n */
    public static final Character m9475n(@AbstractC21186d CharSequence lastOrNull) {
        C19563ae.m10736f(lastOrNull, "$this$lastOrNull");
        if (lastOrNull.length() == 0) {
            return null;
        }
        return Character.valueOf(lastOrNull.charAt(lastOrNull.length() - 1));
    }

    @AbstractC21187e
    /* renamed from: i */
    public static final Character m9487i(@AbstractC21186d CharSequence lastOrNull, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        char charAt;
        C19563ae.m10736f(lastOrNull, "$this$lastOrNull");
        C19563ae.m10736f(predicate, "predicate");
        int length = lastOrNull.length();
        do {
            length--;
            if (length < 0) {
                return null;
            }
            charAt = lastOrNull.charAt(length);
        } while (!predicate.invoke(Character.valueOf(charAt)).booleanValue());
        return Character.valueOf(charAt);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: D */
    private static final char m9570D(@AbstractC21186d CharSequence charSequence) {
        return C19769o.m9539a(charSequence, AbstractC19648e.f60209b);
    }

    @AbstractC19148ah(m14484a = "1.3")
    /* renamed from: a */
    public static final char m9539a(@AbstractC21186d CharSequence random, @AbstractC21186d AbstractC19648e random2) {
        C19563ae.m10736f(random, "$this$random");
        C19563ae.m10736f(random2, "random");
        if (!(random.length() == 0)) {
            return random.charAt(random2.mo10386b(random.length()));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    /* renamed from: o */
    public static final char m9472o(@AbstractC21186d CharSequence single) {
        C19563ae.m10736f(single, "$this$single");
        int length = single.length();
        if (length == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        } else if (length == 1) {
            return single.charAt(0);
        } else {
            throw new IllegalArgumentException("Char sequence has more than one element.");
        }
    }

    /* renamed from: j */
    public static final char m9483j(@AbstractC21186d CharSequence single, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(single, "$this$single");
        C19563ae.m10736f(predicate, "predicate");
        Character ch = null;
        boolean z = false;
        for (int i = 0; i < single.length(); i++) {
            char charAt = single.charAt(i);
            if (predicate.invoke(Character.valueOf(charAt)).booleanValue()) {
                if (!z) {
                    ch = Character.valueOf(charAt);
                    z = true;
                } else {
                    throw new IllegalArgumentException("Char sequence contains more than one matching element.");
                }
            }
        }
        if (!z) {
            throw new NoSuchElementException("Char sequence contains no character matching the predicate.");
        } else if (ch != null) {
            return ch.charValue();
        } else {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Char");
        }
    }

    @AbstractC21187e
    /* renamed from: p */
    public static final Character m9470p(@AbstractC21186d CharSequence singleOrNull) {
        C19563ae.m10736f(singleOrNull, "$this$singleOrNull");
        if (singleOrNull.length() == 1) {
            return Character.valueOf(singleOrNull.charAt(0));
        }
        return null;
    }

    @AbstractC21187e
    /* renamed from: k */
    public static final Character m9480k(@AbstractC21186d CharSequence singleOrNull, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(singleOrNull, "$this$singleOrNull");
        C19563ae.m10736f(predicate, "predicate");
        Character ch = null;
        boolean z = false;
        for (int i = 0; i < singleOrNull.length(); i++) {
            char charAt = singleOrNull.charAt(i);
            if (predicate.invoke(Character.valueOf(charAt)).booleanValue()) {
                if (z) {
                    return null;
                }
                ch = Character.valueOf(charAt);
                z = true;
            }
        }
        if (!z) {
            return null;
        }
        return ch;
    }

    @AbstractC21186d
    /* renamed from: d */
    public static final CharSequence m9514d(@AbstractC21186d CharSequence drop, int i) {
        C19563ae.m10736f(drop, "$this$drop");
        if (i >= 0) {
            return drop.subSequence(C19455o.m11069d(i, drop.length()), drop.length());
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    @AbstractC21186d
    /* renamed from: f */
    public static final String m9499f(@AbstractC21186d String drop, int i) {
        C19563ae.m10736f(drop, "$this$drop");
        if (i >= 0) {
            String substring = drop.substring(C19455o.m11069d(i, drop.length()));
            C19563ae.m10749b(substring, "(this as java.lang.String).substring(startIndex)");
            return substring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    @AbstractC21186d
    /* renamed from: e */
    public static final CharSequence m9506e(@AbstractC21186d CharSequence dropLast, int i) {
        C19563ae.m10736f(dropLast, "$this$dropLast");
        if (i >= 0) {
            return C19769o.m9502f(dropLast, C19455o.m11083c(dropLast.length() - i, 0));
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    @AbstractC21186d
    /* renamed from: g */
    public static final String m9494g(@AbstractC21186d String dropLast, int i) {
        C19563ae.m10736f(dropLast, "$this$dropLast");
        if (i >= 0) {
            return C19769o.m9490h(dropLast, C19455o.m11083c(dropLast.length() - i, 0));
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    @AbstractC21186d
    /* renamed from: l */
    public static final CharSequence m9478l(@AbstractC21186d CharSequence dropLastWhile, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(dropLastWhile, "$this$dropLastWhile");
        C19563ae.m10736f(predicate, "predicate");
        for (int g = C19769o.m9591g(dropLastWhile); g >= 0; g--) {
            if (!predicate.invoke(Character.valueOf(dropLastWhile.charAt(g))).booleanValue()) {
                return dropLastWhile.subSequence(0, g + 1);
            }
        }
        return "";
    }

    @AbstractC21186d
    /* renamed from: d */
    public static final String m9507d(@AbstractC21186d String dropLastWhile, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(dropLastWhile, "$this$dropLastWhile");
        C19563ae.m10736f(predicate, "predicate");
        for (int g = C19769o.m9591g((CharSequence) dropLastWhile); g >= 0; g--) {
            if (!predicate.invoke(Character.valueOf(dropLastWhile.charAt(g))).booleanValue()) {
                String substring = dropLastWhile.substring(0, g + 1);
                C19563ae.m10749b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                return substring;
            }
        }
        return "";
    }

    @AbstractC21186d
    /* renamed from: m */
    public static final CharSequence m9476m(@AbstractC21186d CharSequence dropWhile, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(dropWhile, "$this$dropWhile");
        C19563ae.m10736f(predicate, "predicate");
        int length = dropWhile.length();
        for (int i = 0; i < length; i++) {
            if (!predicate.invoke(Character.valueOf(dropWhile.charAt(i))).booleanValue()) {
                return dropWhile.subSequence(i, dropWhile.length());
            }
        }
        return "";
    }

    @AbstractC21186d
    /* renamed from: e */
    public static final String m9503e(@AbstractC21186d String dropWhile, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(dropWhile, "$this$dropWhile");
        C19563ae.m10736f(predicate, "predicate");
        int length = dropWhile.length();
        for (int i = 0; i < length; i++) {
            if (!predicate.invoke(Character.valueOf(dropWhile.charAt(i))).booleanValue()) {
                String substring = dropWhile.substring(i);
                C19563ae.m10749b(substring, "(this as java.lang.String).substring(startIndex)");
                return substring;
            }
        }
        return "";
    }

    @AbstractC21186d
    /* renamed from: n */
    public static final CharSequence m9474n(@AbstractC21186d CharSequence filter, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(filter, "$this$filter");
        C19563ae.m10736f(predicate, "predicate");
        StringBuilder sb = new StringBuilder();
        int length = filter.length();
        for (int i = 0; i < length; i++) {
            char charAt = filter.charAt(i);
            if (predicate.invoke(Character.valueOf(charAt)).booleanValue()) {
                sb.append(charAt);
            }
        }
        return sb;
    }

    @AbstractC21186d
    /* renamed from: f */
    public static final String m9498f(@AbstractC21186d String filter, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(filter, "$this$filter");
        C19563ae.m10736f(predicate, "predicate");
        String str = filter;
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (predicate.invoke(Character.valueOf(charAt)).booleanValue()) {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        C19563ae.m10749b(sb2, "filterTo(StringBuilder(), predicate).toString()");
        return sb2;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final CharSequence m9541a(@AbstractC21186d CharSequence filterIndexed, @AbstractC21186d AbstractC19529m<? super Integer, ? super Character, Boolean> predicate) {
        C19563ae.m10736f(filterIndexed, "$this$filterIndexed");
        C19563ae.m10736f(predicate, "predicate");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (int i2 = 0; i2 < filterIndexed.length(); i2++) {
            char charAt = filterIndexed.charAt(i2);
            i++;
            if (predicate.invoke(Integer.valueOf(i), Character.valueOf(charAt)).booleanValue()) {
                sb.append(charAt);
            }
        }
        return sb;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final String m9537a(@AbstractC21186d String filterIndexed, @AbstractC21186d AbstractC19529m<? super Integer, ? super Character, Boolean> predicate) {
        C19563ae.m10736f(filterIndexed, "$this$filterIndexed");
        C19563ae.m10736f(predicate, "predicate");
        String str = filterIndexed;
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            i++;
            if (predicate.invoke(Integer.valueOf(i), Character.valueOf(charAt)).booleanValue()) {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        C19563ae.m10749b(sb2, "filterIndexedTo(StringBu…(), predicate).toString()");
        return sb2;
    }

    @AbstractC21186d
    /* renamed from: o */
    public static final CharSequence m9471o(@AbstractC21186d CharSequence filterNot, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(filterNot, "$this$filterNot");
        C19563ae.m10736f(predicate, "predicate");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < filterNot.length(); i++) {
            char charAt = filterNot.charAt(i);
            if (!predicate.invoke(Character.valueOf(charAt)).booleanValue()) {
                sb.append(charAt);
            }
        }
        return sb;
    }

    @AbstractC21186d
    /* renamed from: g */
    public static final String m9493g(@AbstractC21186d String filterNot, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(filterNot, "$this$filterNot");
        C19563ae.m10736f(predicate, "predicate");
        String str = filterNot;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (!predicate.invoke(Character.valueOf(charAt)).booleanValue()) {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        C19563ae.m10749b(sb2, "filterNotTo(StringBuilder(), predicate).toString()");
        return sb2;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <C extends Appendable> C m9554a(@AbstractC21186d CharSequence filterNotTo, @AbstractC21186d C destination, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(filterNotTo, "$this$filterNotTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(predicate, "predicate");
        for (int i = 0; i < filterNotTo.length(); i++) {
            char charAt = filterNotTo.charAt(i);
            if (!predicate.invoke(Character.valueOf(charAt)).booleanValue()) {
                destination.append(charAt);
            }
        }
        return destination;
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final <C extends Appendable> C m9531b(@AbstractC21186d CharSequence filterTo, @AbstractC21186d C destination, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(filterTo, "$this$filterTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(predicate, "predicate");
        int length = filterTo.length();
        for (int i = 0; i < length; i++) {
            char charAt = filterTo.charAt(i);
            if (predicate.invoke(Character.valueOf(charAt)).booleanValue()) {
                destination.append(charAt);
            }
        }
        return destination;
    }

    @AbstractC21186d
    /* renamed from: d */
    public static final CharSequence m9510d(@AbstractC21186d CharSequence slice, @AbstractC21186d C19448k indices) {
        C19563ae.m10736f(slice, "$this$slice");
        C19563ae.m10736f(indices, "indices");
        return indices.mo11035e() ? "" : C19769o.m9713a(slice, indices);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final String m9520b(@AbstractC21186d String slice, @AbstractC21186d C19448k indices) {
        C19563ae.m10736f(slice, "$this$slice");
        C19563ae.m10736f(indices, "indices");
        return indices.mo11035e() ? "" : C19769o.m9682a(slice, indices);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final CharSequence m9551a(@AbstractC21186d CharSequence slice, @AbstractC21186d Iterable<Integer> indices) {
        C19563ae.m10736f(slice, "$this$slice");
        C19563ae.m10736f(indices, "indices");
        int a = C19309u.m11516a(indices, 10);
        if (a == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(a);
        for (Integer num : indices) {
            sb.append(slice.charAt(num.intValue()));
        }
        return sb;
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final String m9538a(@AbstractC21186d String str, Iterable<Integer> iterable) {
        if (str != null) {
            return C19769o.m9551a((CharSequence) str, iterable).toString();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
    }

    @AbstractC21186d
    /* renamed from: f */
    public static final CharSequence m9502f(@AbstractC21186d CharSequence take, int i) {
        C19563ae.m10736f(take, "$this$take");
        if (i >= 0) {
            return take.subSequence(0, C19455o.m11069d(i, take.length()));
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    @AbstractC21186d
    /* renamed from: h */
    public static final String m9490h(@AbstractC21186d String take, int i) {
        C19563ae.m10736f(take, "$this$take");
        if (i >= 0) {
            String substring = take.substring(0, C19455o.m11069d(i, take.length()));
            C19563ae.m10749b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    @AbstractC21186d
    /* renamed from: g */
    public static final CharSequence m9497g(@AbstractC21186d CharSequence takeLast, int i) {
        C19563ae.m10736f(takeLast, "$this$takeLast");
        if (i >= 0) {
            int length = takeLast.length();
            return takeLast.subSequence(length - C19455o.m11069d(i, length), length);
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    @AbstractC21186d
    /* renamed from: i */
    public static final String m9486i(@AbstractC21186d String takeLast, int i) {
        C19563ae.m10736f(takeLast, "$this$takeLast");
        if (i >= 0) {
            int length = takeLast.length();
            String substring = takeLast.substring(length - C19455o.m11069d(i, length));
            C19563ae.m10749b(substring, "(this as java.lang.String).substring(startIndex)");
            return substring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    @AbstractC21186d
    /* renamed from: p */
    public static final CharSequence m9469p(@AbstractC21186d CharSequence takeLastWhile, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(takeLastWhile, "$this$takeLastWhile");
        C19563ae.m10736f(predicate, "predicate");
        for (int g = C19769o.m9591g(takeLastWhile); g >= 0; g--) {
            if (!predicate.invoke(Character.valueOf(takeLastWhile.charAt(g))).booleanValue()) {
                return takeLastWhile.subSequence(g + 1, takeLastWhile.length());
            }
        }
        return takeLastWhile.subSequence(0, takeLastWhile.length());
    }

    @AbstractC21186d
    /* renamed from: h */
    public static final String m9489h(@AbstractC21186d String takeLastWhile, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(takeLastWhile, "$this$takeLastWhile");
        C19563ae.m10736f(predicate, "predicate");
        for (int g = C19769o.m9591g((CharSequence) takeLastWhile); g >= 0; g--) {
            if (!predicate.invoke(Character.valueOf(takeLastWhile.charAt(g))).booleanValue()) {
                String substring = takeLastWhile.substring(g + 1);
                C19563ae.m10749b(substring, "(this as java.lang.String).substring(startIndex)");
                return substring;
            }
        }
        return takeLastWhile;
    }

    @AbstractC21186d
    /* renamed from: q */
    public static final CharSequence m9467q(@AbstractC21186d CharSequence takeWhile, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(takeWhile, "$this$takeWhile");
        C19563ae.m10736f(predicate, "predicate");
        int length = takeWhile.length();
        for (int i = 0; i < length; i++) {
            if (!predicate.invoke(Character.valueOf(takeWhile.charAt(i))).booleanValue()) {
                return takeWhile.subSequence(0, i);
            }
        }
        return takeWhile.subSequence(0, takeWhile.length());
    }

    @AbstractC21186d
    /* renamed from: i */
    public static final String m9485i(@AbstractC21186d String takeWhile, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(takeWhile, "$this$takeWhile");
        C19563ae.m10736f(predicate, "predicate");
        int length = takeWhile.length();
        for (int i = 0; i < length; i++) {
            if (!predicate.invoke(Character.valueOf(takeWhile.charAt(i))).booleanValue()) {
                String substring = takeWhile.substring(0, i);
                C19563ae.m10749b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                return substring;
            }
        }
        return takeWhile;
    }

    @AbstractC21186d
    /* renamed from: q */
    public static final CharSequence m9468q(@AbstractC21186d CharSequence reversed) {
        C19563ae.m10736f(reversed, "$this$reversed");
        StringBuilder reverse = new StringBuilder(reversed).reverse();
        C19563ae.m10749b(reverse, "StringBuilder(this).reverse()");
        return reverse;
    }

    @AbstractC19477f
    /* renamed from: n */
    private static final String m9473n(@AbstractC21186d String str) {
        if (str != null) {
            return C19769o.m9468q((CharSequence) str).toString();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
    }

    @AbstractC21186d
    /* renamed from: r */
    public static final <K, V> Map<K, V> m9465r(@AbstractC21186d CharSequence associate, @AbstractC21186d AbstractC19518b<? super Character, ? extends Pair<? extends K, ? extends V>> transform) {
        C19563ae.m10736f(associate, "$this$associate");
        C19563ae.m10736f(transform, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C19455o.m11083c(C19225au.m13765a(associate.length()), 16));
        for (int i = 0; i < associate.length(); i++) {
            Pair<? extends K, ? extends V> invoke = transform.invoke(Character.valueOf(associate.charAt(i)));
            linkedHashMap.put(invoke.getFirst(), invoke.getSecond());
        }
        return linkedHashMap;
    }

    @AbstractC21186d
    /* renamed from: s */
    public static final <K> Map<K, Character> m9463s(@AbstractC21186d CharSequence associateBy, @AbstractC21186d AbstractC19518b<? super Character, ? extends K> keySelector) {
        C19563ae.m10736f(associateBy, "$this$associateBy");
        C19563ae.m10736f(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C19455o.m11083c(C19225au.m13765a(associateBy.length()), 16));
        for (int i = 0; i < associateBy.length(); i++) {
            char charAt = associateBy.charAt(i);
            linkedHashMap.put(keySelector.invoke(Character.valueOf(charAt)), Character.valueOf(charAt));
        }
        return linkedHashMap;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <K, V> Map<K, V> m9542a(@AbstractC21186d CharSequence associateBy, @AbstractC21186d AbstractC19518b<? super Character, ? extends K> keySelector, @AbstractC21186d AbstractC19518b<? super Character, ? extends V> valueTransform) {
        C19563ae.m10736f(associateBy, "$this$associateBy");
        C19563ae.m10736f(keySelector, "keySelector");
        C19563ae.m10736f(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C19455o.m11083c(C19225au.m13765a(associateBy.length()), 16));
        for (int i = 0; i < associateBy.length(); i++) {
            char charAt = associateBy.charAt(i);
            linkedHashMap.put(keySelector.invoke(Character.valueOf(charAt)), valueTransform.invoke(Character.valueOf(charAt)));
        }
        return linkedHashMap;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <K, M extends Map<? super K, ? super Character>> M m9544a(@AbstractC21186d CharSequence associateByTo, @AbstractC21186d M destination, @AbstractC21186d AbstractC19518b<? super Character, ? extends K> keySelector) {
        C19563ae.m10736f(associateByTo, "$this$associateByTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(keySelector, "keySelector");
        for (int i = 0; i < associateByTo.length(); i++) {
            char charAt = associateByTo.charAt(i);
            destination.put(keySelector.invoke(Character.valueOf(charAt)), Character.valueOf(charAt));
        }
        return destination;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <K, V, M extends Map<? super K, ? super V>> M m9543a(@AbstractC21186d CharSequence associateByTo, @AbstractC21186d M destination, @AbstractC21186d AbstractC19518b<? super Character, ? extends K> keySelector, @AbstractC21186d AbstractC19518b<? super Character, ? extends V> valueTransform) {
        C19563ae.m10736f(associateByTo, "$this$associateByTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(keySelector, "keySelector");
        C19563ae.m10736f(valueTransform, "valueTransform");
        for (int i = 0; i < associateByTo.length(); i++) {
            char charAt = associateByTo.charAt(i);
            destination.put(keySelector.invoke(Character.valueOf(charAt)), valueTransform.invoke(Character.valueOf(charAt)));
        }
        return destination;
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final <K, V, M extends Map<? super K, ? super V>> M m9525b(@AbstractC21186d CharSequence associateTo, @AbstractC21186d M destination, @AbstractC21186d AbstractC19518b<? super Character, ? extends Pair<? extends K, ? extends V>> transform) {
        C19563ae.m10736f(associateTo, "$this$associateTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(transform, "transform");
        for (int i = 0; i < associateTo.length(); i++) {
            Pair<? extends K, ? extends V> invoke = transform.invoke(Character.valueOf(associateTo.charAt(i)));
            destination.put(invoke.getFirst(), invoke.getSecond());
        }
        return destination;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    /* renamed from: t */
    public static final <V> Map<Character, V> m9461t(@AbstractC21186d CharSequence associateWith, @AbstractC21186d AbstractC19518b<? super Character, ? extends V> valueSelector) {
        C19563ae.m10736f(associateWith, "$this$associateWith");
        C19563ae.m10736f(valueSelector, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C19455o.m11083c(C19225au.m13765a(associateWith.length()), 16));
        for (int i = 0; i < associateWith.length(); i++) {
            char charAt = associateWith.charAt(i);
            linkedHashMap.put(Character.valueOf(charAt), valueSelector.invoke(Character.valueOf(charAt)));
        }
        return linkedHashMap;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    /* renamed from: c */
    public static final <V, M extends Map<? super Character, ? super V>> M m9516c(@AbstractC21186d CharSequence associateWithTo, @AbstractC21186d M destination, @AbstractC21186d AbstractC19518b<? super Character, ? extends V> valueSelector) {
        C19563ae.m10736f(associateWithTo, "$this$associateWithTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(valueSelector, "valueSelector");
        for (int i = 0; i < associateWithTo.length(); i++) {
            char charAt = associateWithTo.charAt(i);
            destination.put(Character.valueOf(charAt), valueSelector.invoke(Character.valueOf(charAt)));
        }
        return destination;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <C extends Collection<? super Character>> C m9548a(@AbstractC21186d CharSequence toCollection, @AbstractC21186d C destination) {
        C19563ae.m10736f(toCollection, "$this$toCollection");
        C19563ae.m10736f(destination, "destination");
        for (int i = 0; i < toCollection.length(); i++) {
            destination.add(Character.valueOf(toCollection.charAt(i)));
        }
        return destination;
    }

    @AbstractC21186d
    /* renamed from: r */
    public static final HashSet<Character> m9466r(@AbstractC21186d CharSequence toHashSet) {
        C19563ae.m10736f(toHashSet, "$this$toHashSet");
        return (HashSet) C19769o.m9548a(toHashSet, new HashSet(C19225au.m13765a(toHashSet.length())));
    }

    @AbstractC21186d
    /* renamed from: s */
    public static final List<Character> m9464s(@AbstractC21186d CharSequence toList) {
        C19563ae.m10736f(toList, "$this$toList");
        int length = toList.length();
        if (length == 0) {
            return C19309u.m11549a();
        }
        if (length != 1) {
            return C19769o.m9462t(toList);
        }
        return C19309u.m11555a(Character.valueOf(toList.charAt(0)));
    }

    @AbstractC21186d
    /* renamed from: t */
    public static final List<Character> m9462t(@AbstractC21186d CharSequence toMutableList) {
        C19563ae.m10736f(toMutableList, "$this$toMutableList");
        return (List) C19769o.m9548a(toMutableList, new ArrayList(toMutableList.length()));
    }

    @AbstractC21186d
    /* renamed from: u */
    public static final Set<Character> m9460u(@AbstractC21186d CharSequence toSet) {
        C19563ae.m10736f(toSet, "$this$toSet");
        int length = toSet.length();
        if (length == 0) {
            return C19238bf.m13650a();
        }
        if (length != 1) {
            return (Set) C19769o.m9548a(toSet, new LinkedHashSet(C19225au.m13765a(toSet.length())));
        }
        return C19238bf.m13653a(Character.valueOf(toSet.charAt(0)));
    }

    @AbstractC21186d
    /* renamed from: u */
    public static final <R> List<R> m9459u(@AbstractC21186d CharSequence flatMap, @AbstractC21186d AbstractC19518b<? super Character, ? extends Iterable<? extends R>> transform) {
        C19563ae.m10736f(flatMap, "$this$flatMap");
        C19563ae.m10736f(transform, "transform");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < flatMap.length(); i++) {
            C19309u.m14048a((Collection) arrayList, (Iterable) transform.invoke(Character.valueOf(flatMap.charAt(i))));
        }
        return arrayList;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <R, C extends Collection<? super R>> C m9547a(@AbstractC21186d CharSequence flatMapTo, @AbstractC21186d C destination, @AbstractC21186d AbstractC19518b<? super Character, ? extends Iterable<? extends R>> transform) {
        C19563ae.m10736f(flatMapTo, "$this$flatMapTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(transform, "transform");
        for (int i = 0; i < flatMapTo.length(); i++) {
            C19309u.m14048a((Collection) destination, (Iterable) transform.invoke(Character.valueOf(flatMapTo.charAt(i))));
        }
        return destination;
    }

    @AbstractC21186d
    /* renamed from: v */
    public static final <K> Map<K, List<Character>> m9457v(@AbstractC21186d CharSequence groupBy, @AbstractC21186d AbstractC19518b<? super Character, ? extends K> keySelector) {
        C19563ae.m10736f(groupBy, "$this$groupBy");
        C19563ae.m10736f(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i = 0; i < groupBy.length(); i++) {
            char charAt = groupBy.charAt(i);
            K invoke = keySelector.invoke(Character.valueOf(charAt));
            Object obj = linkedHashMap.get(invoke);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(invoke, obj);
            }
            ((List) obj).add(Character.valueOf(charAt));
        }
        return linkedHashMap;
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final <K, V> Map<K, List<V>> m9523b(@AbstractC21186d CharSequence groupBy, @AbstractC21186d AbstractC19518b<? super Character, ? extends K> keySelector, @AbstractC21186d AbstractC19518b<? super Character, ? extends V> valueTransform) {
        C19563ae.m10736f(groupBy, "$this$groupBy");
        C19563ae.m10736f(keySelector, "keySelector");
        C19563ae.m10736f(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i = 0; i < groupBy.length(); i++) {
            char charAt = groupBy.charAt(i);
            K invoke = keySelector.invoke(Character.valueOf(charAt));
            List<V> list = linkedHashMap.get(invoke);
            if (list == null) {
                list = new ArrayList<>();
                linkedHashMap.put(invoke, list);
            }
            list.add(valueTransform.invoke(Character.valueOf(charAt)));
        }
        return linkedHashMap;
    }

    @AbstractC21186d
    /* renamed from: d */
    public static final <K, M extends Map<? super K, List<Character>>> M m9511d(@AbstractC21186d CharSequence groupByTo, @AbstractC21186d M destination, @AbstractC21186d AbstractC19518b<? super Character, ? extends K> keySelector) {
        C19563ae.m10736f(groupByTo, "$this$groupByTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(keySelector, "keySelector");
        for (int i = 0; i < groupByTo.length(); i++) {
            char charAt = groupByTo.charAt(i);
            K invoke = keySelector.invoke(Character.valueOf(charAt));
            Object obj = destination.get(invoke);
            if (obj == null) {
                obj = new ArrayList();
                destination.put(invoke, obj);
            }
            ((List) obj).add(Character.valueOf(charAt));
        }
        return destination;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC21186d
    /* renamed from: b */
    public static final <K, V, M extends Map<? super K, List<V>>> M m9524b(@AbstractC21186d CharSequence groupByTo, @AbstractC21186d M destination, @AbstractC21186d AbstractC19518b<? super Character, ? extends K> keySelector, @AbstractC21186d AbstractC19518b<? super Character, ? extends V> valueTransform) {
        C19563ae.m10736f(groupByTo, "$this$groupByTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(keySelector, "keySelector");
        C19563ae.m10736f(valueTransform, "valueTransform");
        for (int i = 0; i < groupByTo.length(); i++) {
            char charAt = groupByTo.charAt(i);
            K invoke = keySelector.invoke(Character.valueOf(charAt));
            Object obj = destination.get(invoke);
            if (obj == null) {
                obj = new ArrayList();
                destination.put(invoke, obj);
            }
            ((List) obj).add(valueTransform.invoke(Character.valueOf(charAt)));
        }
        return destination;
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010(\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J\u0015\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0016¨\u0006\b"}, m10020e = {"kotlin/text/StringsKt___StringsKt$groupingBy$1", "Lkotlin/collections/Grouping;", "", "keyOf", "element", "(C)Ljava/lang/Object;", "sourceIterator", "", "kotlin-stdlib"})
    /* renamed from: kotlin.text.z$c */
    /* loaded from: classes.dex */
    public static final class C19784c implements AbstractC19213ai<Character, K> {

        /* renamed from: a */
        final /* synthetic */ CharSequence f60412a;

        /* renamed from: b */
        final /* synthetic */ AbstractC19518b f60413b;

        public C19784c(CharSequence charSequence, AbstractC19518b bVar) {
            this.f60412a = charSequence;
            this.f60413b = bVar;
        }

        @Override // kotlin.collections.AbstractC19213ai
        /* renamed from: a */
        public /* synthetic */ Object mo9445a(Character ch) {
            return m9446a(ch.charValue());
        }

        @Override // kotlin.collections.AbstractC19213ai
        @AbstractC21186d
        /* renamed from: a */
        public Iterator<Character> mo9447a() {
            return C19769o.m9597e(this.f60412a);
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, K] */
        /* renamed from: a */
        public K m9446a(char c) {
            return this.f60413b.invoke(Character.valueOf(c));
        }
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: w */
    public static final <K> AbstractC19213ai<Character, K> m9455w(@AbstractC21186d CharSequence groupingBy, @AbstractC21186d AbstractC19518b<? super Character, ? extends K> keySelector) {
        C19563ae.m10736f(groupingBy, "$this$groupingBy");
        C19563ae.m10736f(keySelector, "keySelector");
        return new C19784c(groupingBy, keySelector);
    }

    @AbstractC21186d
    /* renamed from: x */
    public static final <R> List<R> m9453x(@AbstractC21186d CharSequence map, @AbstractC21186d AbstractC19518b<? super Character, ? extends R> transform) {
        C19563ae.m10736f(map, "$this$map");
        C19563ae.m10736f(transform, "transform");
        ArrayList arrayList = new ArrayList(map.length());
        for (int i = 0; i < map.length(); i++) {
            arrayList.add(transform.invoke(Character.valueOf(map.charAt(i))));
        }
        return arrayList;
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final <R> List<R> m9522b(@AbstractC21186d CharSequence mapIndexed, @AbstractC21186d AbstractC19529m<? super Integer, ? super Character, ? extends R> transform) {
        C19563ae.m10736f(mapIndexed, "$this$mapIndexed");
        C19563ae.m10736f(transform, "transform");
        ArrayList arrayList = new ArrayList(mapIndexed.length());
        int i = 0;
        for (int i2 = 0; i2 < mapIndexed.length(); i2++) {
            char charAt = mapIndexed.charAt(i2);
            Integer valueOf = Integer.valueOf(i);
            i++;
            arrayList.add(transform.invoke(valueOf, Character.valueOf(charAt)));
        }
        return arrayList;
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final <R> List<R> m9515c(@AbstractC21186d CharSequence mapIndexedNotNull, @AbstractC21186d AbstractC19529m<? super Integer, ? super Character, ? extends R> transform) {
        C19563ae.m10736f(mapIndexedNotNull, "$this$mapIndexedNotNull");
        C19563ae.m10736f(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (int i2 = 0; i2 < mapIndexedNotNull.length(); i2++) {
            i++;
            R invoke = transform.invoke(Integer.valueOf(i), Character.valueOf(mapIndexedNotNull.charAt(i2)));
            if (invoke != null) {
                arrayList.add(invoke);
            }
        }
        return arrayList;
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final <R, C extends Collection<? super R>> C m9527b(@AbstractC21186d CharSequence mapIndexedTo, @AbstractC21186d C destination, @AbstractC21186d AbstractC19529m<? super Integer, ? super Character, ? extends R> transform) {
        C19563ae.m10736f(mapIndexedTo, "$this$mapIndexedTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(transform, "transform");
        int i = 0;
        for (int i2 = 0; i2 < mapIndexedTo.length(); i2++) {
            char charAt = mapIndexedTo.charAt(i2);
            Integer valueOf = Integer.valueOf(i);
            i++;
            destination.add(transform.invoke(valueOf, Character.valueOf(charAt)));
        }
        return destination;
    }

    @AbstractC21186d
    /* renamed from: y */
    public static final <R> List<R> m9451y(@AbstractC21186d CharSequence mapNotNull, @AbstractC21186d AbstractC19518b<? super Character, ? extends R> transform) {
        C19563ae.m10736f(mapNotNull, "$this$mapNotNull");
        C19563ae.m10736f(transform, "transform");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < mapNotNull.length(); i++) {
            R invoke = transform.invoke(Character.valueOf(mapNotNull.charAt(i)));
            if (invoke != null) {
                arrayList.add(invoke);
            }
        }
        return arrayList;
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final <R, C extends Collection<? super R>> C m9517c(@AbstractC21186d CharSequence mapTo, @AbstractC21186d C destination, @AbstractC21186d AbstractC19518b<? super Character, ? extends R> transform) {
        C19563ae.m10736f(mapTo, "$this$mapTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(transform, "transform");
        for (int i = 0; i < mapTo.length(); i++) {
            destination.add(transform.invoke(Character.valueOf(mapTo.charAt(i))));
        }
        return destination;
    }

    @AbstractC21186d
    /* renamed from: v */
    public static final Iterable<C19217am<Character>> m9458v(@AbstractC21186d CharSequence withIndex) {
        C19563ae.m10736f(withIndex, "$this$withIndex");
        return new C19218an(new StringsKt___StringsKt$withIndex$1(withIndex));
    }

    /* renamed from: z */
    public static final boolean m9449z(@AbstractC21186d CharSequence all, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(all, "$this$all");
        C19563ae.m10736f(predicate, "predicate");
        for (int i = 0; i < all.length(); i++) {
            if (!predicate.invoke(Character.valueOf(all.charAt(i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: w */
    public static final boolean m9456w(@AbstractC21186d CharSequence any) {
        C19563ae.m10736f(any, "$this$any");
        return !(any.length() == 0);
    }

    /* renamed from: A */
    public static final boolean m9575A(@AbstractC21186d CharSequence any, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(any, "$this$any");
        C19563ae.m10736f(predicate, "predicate");
        for (int i = 0; i < any.length(); i++) {
            if (predicate.invoke(Character.valueOf(any.charAt(i))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @AbstractC19477f
    /* renamed from: E */
    private static final int m9568E(@AbstractC21186d CharSequence charSequence) {
        return charSequence.length();
    }

    /* renamed from: B */
    public static final int m9573B(@AbstractC21186d CharSequence count, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(count, "$this$count");
        C19563ae.m10736f(predicate, "predicate");
        int i = 0;
        for (int i2 = 0; i2 < count.length(); i2++) {
            if (predicate.invoke(Character.valueOf(count.charAt(i2))).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: a */
    public static final <R> R m9550a(@AbstractC21186d CharSequence fold, R r, @AbstractC21186d AbstractC19529m<? super R, ? super Character, ? extends R> operation) {
        C19563ae.m10736f(fold, "$this$fold");
        C19563ae.m10736f(operation, "operation");
        for (int i = 0; i < fold.length(); i++) {
            r = operation.invoke(r, Character.valueOf(fold.charAt(i)));
        }
        return r;
    }

    /* renamed from: a */
    public static final <R> R m9549a(@AbstractC21186d CharSequence foldIndexed, R r, @AbstractC21186d AbstractC19533q<? super Integer, ? super R, ? super Character, ? extends R> operation) {
        C19563ae.m10736f(foldIndexed, "$this$foldIndexed");
        C19563ae.m10736f(operation, "operation");
        int i = 0;
        for (int i2 = 0; i2 < foldIndexed.length(); i2++) {
            char charAt = foldIndexed.charAt(i2);
            Integer valueOf = Integer.valueOf(i);
            i++;
            r = operation.invoke(valueOf, r, Character.valueOf(charAt));
        }
        return r;
    }

    /* renamed from: b */
    public static final <R> R m9530b(@AbstractC21186d CharSequence foldRight, R r, @AbstractC21186d AbstractC19529m<? super Character, ? super R, ? extends R> operation) {
        C19563ae.m10736f(foldRight, "$this$foldRight");
        C19563ae.m10736f(operation, "operation");
        int g = C19769o.m9591g(foldRight);
        while (g >= 0) {
            g--;
            r = operation.invoke(Character.valueOf(foldRight.charAt(g)), r);
        }
        return r;
    }

    /* renamed from: b */
    public static final <R> R m9529b(@AbstractC21186d CharSequence foldRightIndexed, R r, @AbstractC21186d AbstractC19533q<? super Integer, ? super Character, ? super R, ? extends R> operation) {
        C19563ae.m10736f(foldRightIndexed, "$this$foldRightIndexed");
        C19563ae.m10736f(operation, "operation");
        for (int g = C19769o.m9591g(foldRightIndexed); g >= 0; g--) {
            r = operation.invoke(Integer.valueOf(g), Character.valueOf(foldRightIndexed.charAt(g)), r);
        }
        return r;
    }

    /* renamed from: C */
    public static final void m9571C(@AbstractC21186d CharSequence forEach, @AbstractC21186d AbstractC19518b<? super Character, C19193bi> action) {
        C19563ae.m10736f(forEach, "$this$forEach");
        C19563ae.m10736f(action, "action");
        for (int i = 0; i < forEach.length(); i++) {
            action.invoke(Character.valueOf(forEach.charAt(i)));
        }
    }

    /* renamed from: d */
    public static final void m9508d(@AbstractC21186d CharSequence forEachIndexed, @AbstractC21186d AbstractC19529m<? super Integer, ? super Character, C19193bi> action) {
        C19563ae.m10736f(forEachIndexed, "$this$forEachIndexed");
        C19563ae.m10736f(action, "action");
        int i = 0;
        for (int i2 = 0; i2 < forEachIndexed.length(); i2++) {
            char charAt = forEachIndexed.charAt(i2);
            Integer valueOf = Integer.valueOf(i);
            i++;
            action.invoke(valueOf, Character.valueOf(charAt));
        }
    }

    @AbstractC21187e
    /* renamed from: x */
    public static final Character m9454x(@AbstractC21186d CharSequence max) {
        C19563ae.m10736f(max, "$this$max");
        int i = 1;
        if (max.length() == 0) {
            return null;
        }
        char charAt = max.charAt(0);
        int g = C19769o.m9591g(max);
        if (1 <= g) {
            while (true) {
                char charAt2 = max.charAt(i);
                if (charAt < charAt2) {
                    charAt = charAt2;
                }
                if (i == g) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(charAt);
    }

    @AbstractC21187e
    /* renamed from: D */
    public static final <R extends Comparable<? super R>> Character m9569D(@AbstractC21186d CharSequence maxBy, @AbstractC21186d AbstractC19518b<? super Character, ? extends R> selector) {
        C19563ae.m10736f(maxBy, "$this$maxBy");
        C19563ae.m10736f(selector, "selector");
        int i = 1;
        if (maxBy.length() == 0) {
            return null;
        }
        char charAt = maxBy.charAt(0);
        int g = C19769o.m9591g(maxBy);
        if (g == 0) {
            return Character.valueOf(charAt);
        }
        R invoke = selector.invoke(Character.valueOf(charAt));
        if (1 <= g) {
            while (true) {
                char charAt2 = maxBy.charAt(i);
                R invoke2 = selector.invoke(Character.valueOf(charAt2));
                if (invoke.compareTo(invoke2) < 0) {
                    charAt = charAt2;
                    invoke = invoke2;
                }
                if (i == g) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(charAt);
    }

    @AbstractC21187e
    /* renamed from: a */
    public static final Character m9545a(@AbstractC21186d CharSequence maxWith, @AbstractC21186d Comparator<? super Character> comparator) {
        C19563ae.m10736f(maxWith, "$this$maxWith");
        C19563ae.m10736f(comparator, "comparator");
        int i = 1;
        if (maxWith.length() == 0) {
            return null;
        }
        char charAt = maxWith.charAt(0);
        int g = C19769o.m9591g(maxWith);
        if (1 <= g) {
            while (true) {
                char charAt2 = maxWith.charAt(i);
                if (comparator.compare(Character.valueOf(charAt), Character.valueOf(charAt2)) < 0) {
                    charAt = charAt2;
                }
                if (i == g) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(charAt);
    }

    @AbstractC21187e
    /* renamed from: y */
    public static final Character m9452y(@AbstractC21186d CharSequence min) {
        C19563ae.m10736f(min, "$this$min");
        int i = 1;
        if (min.length() == 0) {
            return null;
        }
        char charAt = min.charAt(0);
        int g = C19769o.m9591g(min);
        if (1 <= g) {
            while (true) {
                char charAt2 = min.charAt(i);
                if (charAt > charAt2) {
                    charAt = charAt2;
                }
                if (i == g) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(charAt);
    }

    @AbstractC21187e
    /* renamed from: E */
    public static final <R extends Comparable<? super R>> Character m9567E(@AbstractC21186d CharSequence minBy, @AbstractC21186d AbstractC19518b<? super Character, ? extends R> selector) {
        C19563ae.m10736f(minBy, "$this$minBy");
        C19563ae.m10736f(selector, "selector");
        int i = 1;
        if (minBy.length() == 0) {
            return null;
        }
        char charAt = minBy.charAt(0);
        int g = C19769o.m9591g(minBy);
        if (g == 0) {
            return Character.valueOf(charAt);
        }
        R invoke = selector.invoke(Character.valueOf(charAt));
        if (1 <= g) {
            while (true) {
                char charAt2 = minBy.charAt(i);
                R invoke2 = selector.invoke(Character.valueOf(charAt2));
                if (invoke.compareTo(invoke2) > 0) {
                    charAt = charAt2;
                    invoke = invoke2;
                }
                if (i == g) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(charAt);
    }

    @AbstractC21187e
    /* renamed from: b */
    public static final Character m9526b(@AbstractC21186d CharSequence minWith, @AbstractC21186d Comparator<? super Character> comparator) {
        C19563ae.m10736f(minWith, "$this$minWith");
        C19563ae.m10736f(comparator, "comparator");
        int i = 1;
        if (minWith.length() == 0) {
            return null;
        }
        char charAt = minWith.charAt(0);
        int g = C19769o.m9591g(minWith);
        if (1 <= g) {
            while (true) {
                char charAt2 = minWith.charAt(i);
                if (comparator.compare(Character.valueOf(charAt), Character.valueOf(charAt2)) > 0) {
                    charAt = charAt2;
                }
                if (i == g) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(charAt);
    }

    /* renamed from: z */
    public static final boolean m9450z(@AbstractC21186d CharSequence none) {
        C19563ae.m10736f(none, "$this$none");
        return none.length() == 0;
    }

    /* renamed from: F */
    public static final boolean m9566F(@AbstractC21186d CharSequence none, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(none, "$this$none");
        C19563ae.m10736f(predicate, "predicate");
        for (int i = 0; i < none.length(); i++) {
            if (predicate.invoke(Character.valueOf(none.charAt(i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: G */
    public static final <S extends CharSequence> S m9565G(@AbstractC21186d S onEach, @AbstractC21186d AbstractC19518b<? super Character, C19193bi> action) {
        C19563ae.m10736f(onEach, "$this$onEach");
        C19563ae.m10736f(action, "action");
        for (int i = 0; i < onEach.length(); i++) {
            action.invoke(Character.valueOf(onEach.charAt(i)));
        }
        return onEach;
    }

    /* renamed from: e */
    public static final char m9504e(@AbstractC21186d CharSequence reduce, @AbstractC21186d AbstractC19529m<? super Character, ? super Character, Character> operation) {
        C19563ae.m10736f(reduce, "$this$reduce");
        C19563ae.m10736f(operation, "operation");
        int i = 1;
        if (!(reduce.length() == 0)) {
            char charAt = reduce.charAt(0);
            int g = C19769o.m9591g(reduce);
            if (1 <= g) {
                while (true) {
                    charAt = operation.invoke(Character.valueOf(charAt), Character.valueOf(reduce.charAt(i))).charValue();
                    if (i == g) {
                        break;
                    }
                    i++;
                }
            }
            return charAt;
        }
        throw new UnsupportedOperationException("Empty char sequence can't be reduced.");
    }

    /* renamed from: a */
    public static final char m9540a(@AbstractC21186d CharSequence reduceIndexed, @AbstractC21186d AbstractC19533q<? super Integer, ? super Character, ? super Character, Character> operation) {
        C19563ae.m10736f(reduceIndexed, "$this$reduceIndexed");
        C19563ae.m10736f(operation, "operation");
        int i = 1;
        if (!(reduceIndexed.length() == 0)) {
            char charAt = reduceIndexed.charAt(0);
            int g = C19769o.m9591g(reduceIndexed);
            if (1 <= g) {
                while (true) {
                    charAt = operation.invoke(Integer.valueOf(i), Character.valueOf(charAt), Character.valueOf(reduceIndexed.charAt(i))).charValue();
                    if (i == g) {
                        break;
                    }
                    i++;
                }
            }
            return charAt;
        }
        throw new UnsupportedOperationException("Empty char sequence can't be reduced.");
    }

    /* renamed from: f */
    public static final char m9500f(@AbstractC21186d CharSequence reduceRight, @AbstractC21186d AbstractC19529m<? super Character, ? super Character, Character> operation) {
        C19563ae.m10736f(reduceRight, "$this$reduceRight");
        C19563ae.m10736f(operation, "operation");
        int g = C19769o.m9591g(reduceRight);
        if (g >= 0) {
            int i = g - 1;
            char charAt = reduceRight.charAt(g);
            while (i >= 0) {
                i--;
                charAt = operation.invoke(Character.valueOf(reduceRight.charAt(i)), Character.valueOf(charAt)).charValue();
            }
            return charAt;
        }
        throw new UnsupportedOperationException("Empty char sequence can't be reduced.");
    }

    /* renamed from: b */
    public static final char m9521b(@AbstractC21186d CharSequence reduceRightIndexed, @AbstractC21186d AbstractC19533q<? super Integer, ? super Character, ? super Character, Character> operation) {
        C19563ae.m10736f(reduceRightIndexed, "$this$reduceRightIndexed");
        C19563ae.m10736f(operation, "operation");
        int g = C19769o.m9591g(reduceRightIndexed);
        if (g >= 0) {
            char charAt = reduceRightIndexed.charAt(g);
            for (int i = g - 1; i >= 0; i--) {
                charAt = operation.invoke(Integer.valueOf(i), Character.valueOf(reduceRightIndexed.charAt(i)), Character.valueOf(charAt)).charValue();
            }
            return charAt;
        }
        throw new UnsupportedOperationException("Empty char sequence can't be reduced.");
    }

    /* renamed from: H */
    public static final int m9564H(@AbstractC21186d CharSequence sumBy, @AbstractC21186d AbstractC19518b<? super Character, Integer> selector) {
        C19563ae.m10736f(sumBy, "$this$sumBy");
        C19563ae.m10736f(selector, "selector");
        int i = 0;
        for (int i2 = 0; i2 < sumBy.length(); i2++) {
            i += selector.invoke(Character.valueOf(sumBy.charAt(i2))).intValue();
        }
        return i;
    }

    /* renamed from: I */
    public static final double m9563I(@AbstractC21186d CharSequence sumByDouble, @AbstractC21186d AbstractC19518b<? super Character, Double> selector) {
        C19563ae.m10736f(sumByDouble, "$this$sumByDouble");
        C19563ae.m10736f(selector, "selector");
        double d = 0.0d;
        for (int i = 0; i < sumByDouble.length(); i++) {
            d += selector.invoke(Character.valueOf(sumByDouble.charAt(i))).doubleValue();
        }
        return d;
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC21186d
    /* renamed from: h */
    public static final List<String> m9492h(@AbstractC21186d CharSequence chunked, int i) {
        C19563ae.m10736f(chunked, "$this$chunked");
        return C19769o.m9559a(chunked, i, i, true);
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC21186d
    /* renamed from: a */
    public static final <R> List<R> m9555a(@AbstractC21186d CharSequence chunked, int i, @AbstractC21186d AbstractC19518b<? super CharSequence, ? extends R> transform) {
        C19563ae.m10736f(chunked, "$this$chunked");
        C19563ae.m10736f(transform, "transform");
        return C19769o.m9557a(chunked, i, i, true, (AbstractC19518b) transform);
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC21186d
    /* renamed from: i */
    public static final AbstractC19710m<String> m9488i(@AbstractC21186d CharSequence chunkedSequence, int i) {
        C19563ae.m10736f(chunkedSequence, "$this$chunkedSequence");
        return C19769o.m9532b(chunkedSequence, i, StringsKt___StringsKt$chunkedSequence$1.INSTANCE);
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC21186d
    /* renamed from: b */
    public static final <R> AbstractC19710m<R> m9532b(@AbstractC21186d CharSequence chunkedSequence, int i, @AbstractC21186d AbstractC19518b<? super CharSequence, ? extends R> transform) {
        C19563ae.m10736f(chunkedSequence, "$this$chunkedSequence");
        C19563ae.m10736f(transform, "transform");
        return C19769o.m9534b(chunkedSequence, i, i, true, (AbstractC19518b) transform);
    }

    @AbstractC21186d
    /* renamed from: J */
    public static final Pair<CharSequence, CharSequence> m9562J(@AbstractC21186d CharSequence partition, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(partition, "$this$partition");
        C19563ae.m10736f(predicate, "predicate");
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for (int i = 0; i < partition.length(); i++) {
            char charAt = partition.charAt(i);
            if (predicate.invoke(Character.valueOf(charAt)).booleanValue()) {
                sb.append(charAt);
            } else {
                sb2.append(charAt);
            }
        }
        return new Pair<>(sb, sb2);
    }

    @AbstractC21186d
    /* renamed from: j */
    public static final Pair<String, String> m9482j(@AbstractC21186d String partition, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(partition, "$this$partition");
        C19563ae.m10736f(predicate, "predicate");
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        int length = partition.length();
        for (int i = 0; i < length; i++) {
            char charAt = partition.charAt(i);
            if (predicate.invoke(Character.valueOf(charAt)).booleanValue()) {
                sb.append(charAt);
            } else {
                sb2.append(charAt);
            }
        }
        return new Pair<>(sb.toString(), sb2.toString());
    }

    /* renamed from: a */
    public static /* synthetic */ List m9558a(CharSequence charSequence, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return C19769o.m9559a(charSequence, i, i2, z);
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC21186d
    /* renamed from: a */
    public static final List<String> m9559a(@AbstractC21186d CharSequence windowed, int i, int i2, boolean z) {
        C19563ae.m10736f(windowed, "$this$windowed");
        return C19769o.m9557a(windowed, i, i2, z, StringsKt___StringsKt$windowed$1.INSTANCE);
    }

    /* renamed from: a */
    public static /* synthetic */ List m9556a(CharSequence charSequence, int i, int i2, boolean z, AbstractC19518b bVar, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return C19769o.m9557a(charSequence, i, i2, z, bVar);
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC21186d
    /* renamed from: a */
    public static final <R> List<R> m9557a(@AbstractC21186d CharSequence windowed, int i, int i2, boolean z, @AbstractC21186d AbstractC19518b<? super CharSequence, ? extends R> transform) {
        C19563ae.m10736f(windowed, "$this$windowed");
        C19563ae.m10736f(transform, "transform");
        C19243bk.m13628a(i, i2);
        int length = windowed.length();
        ArrayList arrayList = new ArrayList(((length + i2) - 1) / i2);
        int i3 = 0;
        while (i3 < length) {
            int i4 = i3 + i;
            if (i4 > length) {
                if (!z) {
                    break;
                }
                i4 = length;
            }
            arrayList.add(transform.invoke(windowed.subSequence(i3, i4)));
            i3 += i2;
        }
        return arrayList;
    }

    /* renamed from: b */
    public static /* synthetic */ AbstractC19710m m9535b(CharSequence charSequence, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return C19769o.m9536b(charSequence, i, i2, z);
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC21186d
    /* renamed from: b */
    public static final AbstractC19710m<String> m9536b(@AbstractC21186d CharSequence windowedSequence, int i, int i2, boolean z) {
        C19563ae.m10736f(windowedSequence, "$this$windowedSequence");
        return C19769o.m9534b(windowedSequence, i, i2, z, StringsKt___StringsKt$windowedSequence$1.INSTANCE);
    }

    /* renamed from: b */
    public static /* synthetic */ AbstractC19710m m9533b(CharSequence charSequence, int i, int i2, boolean z, AbstractC19518b bVar, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return C19769o.m9534b(charSequence, i, i2, z, bVar);
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC21186d
    /* renamed from: b */
    public static final <R> AbstractC19710m<R> m9534b(@AbstractC21186d CharSequence windowedSequence, int i, int i2, boolean z, @AbstractC21186d AbstractC19518b<? super CharSequence, ? extends R> transform) {
        C19563ae.m10736f(windowedSequence, "$this$windowedSequence");
        C19563ae.m10736f(transform, "transform");
        C19243bk.m13628a(i, i2);
        return C19713p.m10067u(C19309u.m13992J(C19455o.m11133a((C19445i) (z ? C19769o.m9592f(windowedSequence) : C19455o.m11107b(0, (windowedSequence.length() - i) + 1)), i2)), new StringsKt___StringsKt$windowedSequence$2(windowedSequence, transform, i));
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <V> List<V> m9552a(@AbstractC21186d CharSequence zip, @AbstractC21186d CharSequence other, @AbstractC21186d AbstractC19529m<? super Character, ? super Character, ? extends V> transform) {
        C19563ae.m10736f(zip, "$this$zip");
        C19563ae.m10736f(other, "other");
        C19563ae.m10736f(transform, "transform");
        int min = Math.min(zip.length(), other.length());
        ArrayList arrayList = new ArrayList(min);
        for (int i = 0; i < min; i++) {
            arrayList.add(transform.invoke(Character.valueOf(zip.charAt(i)), Character.valueOf(other.charAt(i))));
        }
        return arrayList;
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC21186d
    /* renamed from: g */
    public static final <R> List<R> m9495g(@AbstractC21186d CharSequence zipWithNext, @AbstractC21186d AbstractC19529m<? super Character, ? super Character, ? extends R> transform) {
        C19563ae.m10736f(zipWithNext, "$this$zipWithNext");
        C19563ae.m10736f(transform, "transform");
        int length = zipWithNext.length() - 1;
        if (length < 1) {
            return C19309u.m11549a();
        }
        ArrayList arrayList = new ArrayList(length);
        int i = 0;
        while (i < length) {
            i++;
            arrayList.add(transform.invoke(Character.valueOf(zipWithNext.charAt(i)), Character.valueOf(zipWithNext.charAt(i))));
        }
        return arrayList;
    }

    @AbstractC21186d
    /* renamed from: B */
    public static final Iterable<Character> m9574B(@AbstractC21186d CharSequence asIterable) {
        C19563ae.m10736f(asIterable, "$this$asIterable");
        if (asIterable instanceof String) {
            if (asIterable.length() == 0) {
                return C19309u.m11549a();
            }
        }
        return new C19782a(asIterable);
    }

    @AbstractC21186d
    /* renamed from: C */
    public static final AbstractC19710m<Character> m9572C(@AbstractC21186d CharSequence asSequence) {
        C19563ae.m10736f(asSequence, "$this$asSequence");
        if (asSequence instanceof String) {
            if (asSequence.length() == 0) {
                return C19713p.m10205b();
            }
        }
        return new C19783b(asSequence);
    }

    @AbstractC19477f
    /* renamed from: K */
    private static final Character m9561K(@AbstractC21186d CharSequence charSequence, AbstractC19518b<? super Character, Boolean> bVar) {
        for (int i = 0; i < charSequence.length(); i++) {
            char charAt = charSequence.charAt(i);
            if (bVar.invoke(Character.valueOf(charAt)).booleanValue()) {
                return Character.valueOf(charAt);
            }
        }
        return null;
    }

    @AbstractC19477f
    /* renamed from: L */
    private static final Character m9560L(@AbstractC21186d CharSequence charSequence, AbstractC19518b<? super Character, Boolean> bVar) {
        char charAt;
        int length = charSequence.length();
        do {
            length--;
            if (length < 0) {
                return null;
            }
            charAt = charSequence.charAt(length);
        } while (!bVar.invoke(Character.valueOf(charAt)).booleanValue());
        return Character.valueOf(charAt);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <C extends Appendable> C m9553a(@AbstractC21186d CharSequence filterIndexedTo, @AbstractC21186d C destination, @AbstractC21186d AbstractC19529m<? super Integer, ? super Character, Boolean> predicate) {
        C19563ae.m10736f(filterIndexedTo, "$this$filterIndexedTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(predicate, "predicate");
        int i = 0;
        for (int i2 = 0; i2 < filterIndexedTo.length(); i2++) {
            char charAt = filterIndexedTo.charAt(i2);
            i++;
            if (predicate.invoke(Integer.valueOf(i), Character.valueOf(charAt)).booleanValue()) {
                destination.append(charAt);
            }
        }
        return destination;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <R, C extends Collection<? super R>> C m9546a(@AbstractC21186d CharSequence mapIndexedNotNullTo, @AbstractC21186d C destination, @AbstractC21186d AbstractC19529m<? super Integer, ? super Character, ? extends R> transform) {
        C19563ae.m10736f(mapIndexedNotNullTo, "$this$mapIndexedNotNullTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(transform, "transform");
        int i = 0;
        for (int i2 = 0; i2 < mapIndexedNotNullTo.length(); i2++) {
            i++;
            R invoke = transform.invoke(Integer.valueOf(i), Character.valueOf(mapIndexedNotNullTo.charAt(i2)));
            if (invoke != null) {
                destination.add(invoke);
            }
        }
        return destination;
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final <R, C extends Collection<? super R>> C m9528b(@AbstractC21186d CharSequence mapNotNullTo, @AbstractC21186d C destination, @AbstractC21186d AbstractC19518b<? super Character, ? extends R> transform) {
        C19563ae.m10736f(mapNotNullTo, "$this$mapNotNullTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(transform, "transform");
        for (int i = 0; i < mapNotNullTo.length(); i++) {
            R invoke = transform.invoke(Character.valueOf(mapNotNullTo.charAt(i)));
            if (invoke != null) {
                destination.add(invoke);
            }
        }
        return destination;
    }

    @AbstractC21186d
    /* renamed from: d */
    public static final List<Pair<Character, Character>> m9512d(@AbstractC21186d CharSequence zip, @AbstractC21186d CharSequence other) {
        C19563ae.m10736f(zip, "$this$zip");
        C19563ae.m10736f(other, "other");
        int min = Math.min(zip.length(), other.length());
        ArrayList arrayList = new ArrayList(min);
        for (int i = 0; i < min; i++) {
            arrayList.add(C19159ao.m14466a(Character.valueOf(zip.charAt(i)), Character.valueOf(other.charAt(i))));
        }
        return arrayList;
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC21186d
    /* renamed from: A */
    public static final List<Pair<Character, Character>> m9576A(@AbstractC21186d CharSequence zipWithNext) {
        C19563ae.m10736f(zipWithNext, "$this$zipWithNext");
        int length = zipWithNext.length() - 1;
        if (length < 1) {
            return C19309u.m11549a();
        }
        ArrayList arrayList = new ArrayList(length);
        int i = 0;
        while (i < length) {
            char charAt = zipWithNext.charAt(i);
            i++;
            arrayList.add(C19159ao.m14466a(Character.valueOf(charAt), Character.valueOf(zipWithNext.charAt(i))));
        }
        return arrayList;
    }
}
