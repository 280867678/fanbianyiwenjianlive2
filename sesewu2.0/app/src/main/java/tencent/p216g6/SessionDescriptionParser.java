package tencent.p216g6;

import java.util.regex.Pattern;
import tencent.p216g6.MediaDescription;
import tencent.p216g6.SessionDescription;
import tencent.p679v4.ParserException;

/* renamed from: tencent.g6.b0 */
/* loaded from: classes.dex */
public final class SessionDescriptionParser {

    /* renamed from: a */
    public static final Pattern f9675a = Pattern.compile("([a-z])=\\s?(.+)");

    /* renamed from: b */
    public static final Pattern f9676b = Pattern.compile("([0-9A-Za-z-]+)(?::(.*))?");

    /* renamed from: c */
    public static final Pattern f9677c = Pattern.compile("(\\S+)\\s(\\S+)\\s(\\S+)\\s(\\S+)");

    /* renamed from: a */
    public static void m8481a(SessionDescription.C2101b bVar, MediaDescription.C2110b bVar2) {
        try {
            bVar.f9661b.m9421b(bVar2.m8479a());
        } catch (IllegalArgumentException | IllegalStateException e) {
            throw new ParserException(e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0235, code lost:
        continue;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static tencent.p216g6.SessionDescription m8480b(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 674
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p216g6.SessionDescriptionParser.m8480b(java.lang.String):tencent.g6.a0");
    }
}
