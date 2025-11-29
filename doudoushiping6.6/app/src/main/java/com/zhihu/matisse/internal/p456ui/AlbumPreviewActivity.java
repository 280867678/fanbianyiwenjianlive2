package com.zhihu.matisse.internal.p456ui;

import android.database.Cursor;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import com.zhihu.matisse.internal.entity.Album;
import com.zhihu.matisse.internal.entity.Item;
import com.zhihu.matisse.internal.model.AlbumMediaCollection;
import com.zhihu.matisse.internal.p456ui.adapter.PreviewPagerAdapter;
import java.util.ArrayList;

/* renamed from: com.zhihu.matisse.internal.ui.AlbumPreviewActivity */
/* loaded from: classes5.dex */
public class AlbumPreviewActivity extends BasePreviewActivity implements AlbumMediaCollection.AbstractC17406a {

    /* renamed from: a */
    public static final String f55318a = "extra_album";

    /* renamed from: b */
    public static final String f55319b = "extra_item";

    /* renamed from: o */
    private AlbumMediaCollection f55320o = new AlbumMediaCollection();

    /* renamed from: p */
    private boolean f55321p;

    @Override // com.zhihu.matisse.internal.model.AlbumMediaCollection.AbstractC17406a
    /* renamed from: a */
    public void mo18366a() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.zhihu.matisse.internal.p456ui.BasePreviewActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        this.f55320o.m18397a(this, this);
        this.f55320o.m18395a((Album) getIntent().getParcelableExtra("extra_album"));
        Item item = (Item) getIntent().getParcelableExtra("extra_item");
        if (this.f55327g.f55258f) {
            this.f55330j.setCheckedNum(this.f55326f.m18378f(item));
        } else {
            this.f55330j.setChecked(this.f55326f.m18384c(item));
        }
        m18371a(item);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f55320o.m18398a();
    }

    @Override // com.zhihu.matisse.internal.model.AlbumMediaCollection.AbstractC17406a
    /* renamed from: a */
    public void mo18365a(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(Item.m18428a(cursor));
        }
        PreviewPagerAdapter previewPagerAdapter = (PreviewPagerAdapter) this.f55328h.getAdapter();
        previewPagerAdapter.m18348a(arrayList);
        previewPagerAdapter.notifyDataSetChanged();
        if (!this.f55321p) {
            this.f55321p = true;
            int indexOf = arrayList.indexOf((Item) getIntent().getParcelableExtra("extra_item"));
            this.f55328h.setCurrentItem(indexOf, false);
            this.f55334n = indexOf;
        }
    }
}
