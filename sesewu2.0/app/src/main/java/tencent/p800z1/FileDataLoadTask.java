package tencent.p800z1;

import java.util.List;
import java.util.regex.Pattern;
import tencent.p707w1.Chapter;
import tencent.p738x1.IChapter;
import tencent.p738x1.ITxtTask;

/* renamed from: tencent.z1.d */
/* loaded from: classes.dex */
public class FileDataLoadTask implements ITxtTask {

    /* renamed from: a */
    public boolean f26839a = false;

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e5, code lost:
        if (r7 == null) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010e  */
    /* JADX WARN: Type inference failed for: r11v0, types: [tencent.z1.d] */
    /* JADX WARN: Type inference failed for: r7v10, types: [int] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v13, types: [tencent.x1.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // tencent.p738x1.ITxtTask
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo437a(tencent.p738x1.ILoadListener r12, tencent.p769y1.TxtReaderContext r13) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p800z1.FileDataLoadTask.mo437a(tencent.x1.c, tencent.y1.s):void");
    }

    /* renamed from: b */
    public final IChapter m440b(String str, int i, int i2, int i3) {
        if ((str.trim().startsWith("第") || str.contains("第")) && Pattern.compile("(^.{0,3}\\s*第)(.{1,9})[章节卷集部篇回](\\s*)").matcher(str).find()) {
            return new Chapter(i, i3, str, i2, i2, 0, str.length());
        }
        return null;
    }

    /* renamed from: c */
    public final void m439c(List<IChapter> list, int i) {
        if (list != null && list.size() > 0) {
            int size = list.size();
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                IChapter bVar = list.get(i2);
                if (i3 < size) {
                    int c = bVar.mo1643c();
                    int e = list.get(i3).mo1641e() - 1;
                    if (e >= c) {
                        c = e;
                    }
                    bVar.mo1642d(c);
                } else {
                    bVar.mo1642d(Math.max(i - 1, 0));
                }
                i2 = i3;
            }
        }
    }
}
