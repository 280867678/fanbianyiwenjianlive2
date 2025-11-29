package com.google.android.exoplayer2.util;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import com.aliyun.utils.DeviceInfoUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.R$layout;
import com.cxw.hv_zlt.bean.FindEntity;
import com.cxw.hv_zlt.p027ui.activity.VideosInTagActivity;

/* renamed from: com.google.android.exoplayer2.util.j6 */
/* loaded from: classes6.dex */
public final class C1524j6 extends ooooO000<FindEntity.Week> {
    /* renamed from: OooOo0 */
    public void OooO0O0(BaseViewHolder baseViewHolder, FindEntity.Week week) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(week, "data");
        RequestManager with = Glide.with(OooO0oo());
        with.load("Zlt" + week.getCover()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    @Override // com.google.android.exoplayer2.util.ooooO000
    public int OooOo00() {
        return R$layout.zlt_find_item_binder_pic_layout;
    }

    /* renamed from: OooOo0O */
    public void OooOO0o(BaseViewHolder baseViewHolder, View view, FindEntity.Week week, int i) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(view, "view");
        C1907tw.OooO0o0(week, "data");
        super.OooOO0o(baseViewHolder, view, week, i);
        OooO0oo().startActivity(new Intent(OooO0oo(), VideosInTagActivity.class).putExtra(DeviceInfoUtils.UUID_PROP, week.getWeek_uuid()).putExtra("CategoryName", "麻豆").putExtra("SelectType", 1));
    }
}
