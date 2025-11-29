package com.seven.movie.home.mvp.ui.adapter.content;

import androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/seven/movie/home/mvp/ui/adapter/content/ContentMultiTypeAdapter$onAttachedToRecyclerView$1", "Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;", "getSpanSize", "", "position", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ContentMultiTypeAdapter$onAttachedToRecyclerView$1 extends SpanSizeLookup {
    final /* synthetic */ LayoutManager $layoutManager;
    final /* synthetic */ ContentMultiTypeAdapter this$0;

    ContentMultiTypeAdapter$onAttachedToRecyclerView$1(ContentMultiTypeAdapter contentMultiTypeAdapter, LayoutManager layoutManager) {
        this.this$0 = contentMultiTypeAdapter;
        this.$layoutManager = layoutManager;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int getSpanSize(int r4) {
        /*
        r3 = this;
        r0 = r3.$layoutManager;
        r0 = (androidx.recyclerview.widget.GridLayoutManager) r0;
        r0 = r0.getSpanCount();
        r1 = r3.this$0;
        r4 = r1.getItem(r4);
        r4 = (com.seven.movie.commonres.adapter.multihelper.MultiTypeItem) r4;
        if (r4 == 0) goto L_0x001b;
    L_0x0012:
        r4 = r4.getItemType();
        r4 = java.lang.Integer.valueOf(r4);
        goto L_0x001c;
    L_0x001b:
        r4 = 0;
    L_0x001c:
        if (r4 != 0) goto L_0x001f;
    L_0x001e:
        goto L_0x0027;
    L_0x001f:
        r1 = r4.intValue();
        r2 = 1;
        if (r1 != r2) goto L_0x0027;
    L_0x0026:
        goto L_0x0047;
    L_0x0027:
        if (r4 != 0) goto L_0x002a;
    L_0x0029:
        goto L_0x0032;
    L_0x002a:
        r1 = r4.intValue();
        r2 = 2;
        if (r1 != r2) goto L_0x0032;
    L_0x0031:
        goto L_0x0047;
    L_0x0032:
        if (r4 != 0) goto L_0x0035;
    L_0x0034:
        goto L_0x003d;
    L_0x0035:
        r1 = r4.intValue();
        r2 = 3;
        if (r1 != r2) goto L_0x003d;
    L_0x003c:
        goto L_0x0047;
    L_0x003d:
        r1 = 7;
        if (r4 != 0) goto L_0x0041;
    L_0x0040:
        goto L_0x004a;
    L_0x0041:
        r2 = r4.intValue();
        if (r2 != r1) goto L_0x004a;
    L_0x0047:
        r0 = r0 / 1;
        goto L_0x006e;
    L_0x004a:
        r1 = 4;
        if (r4 != 0) goto L_0x004e;
    L_0x004d:
        goto L_0x0055;
    L_0x004e:
        r2 = r4.intValue();
        if (r2 != r1) goto L_0x0055;
    L_0x0054:
        goto L_0x005f;
    L_0x0055:
        r1 = 6;
        if (r4 != 0) goto L_0x0059;
    L_0x0058:
        goto L_0x0062;
    L_0x0059:
        r2 = r4.intValue();
        if (r2 != r1) goto L_0x0062;
    L_0x005f:
        r0 = r0 / 2;
        goto L_0x006e;
    L_0x0062:
        r1 = 5;
        if (r4 != 0) goto L_0x0066;
    L_0x0065:
        goto L_0x006e;
    L_0x0066:
        r4 = r4.intValue();
        if (r4 != r1) goto L_0x006e;
    L_0x006c:
        r0 = r0 / 3;
    L_0x006e:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.home.mvp.ui.adapter.content.ContentMultiTypeAdapter$onAttachedToRecyclerView$1.getSpanSize(int):int");
    }
}
