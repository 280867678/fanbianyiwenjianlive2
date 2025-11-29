package com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui;

import android.database.Cursor;
import android.os.Bundle;
import android.support.annotation.Nullable;
import com.slzhibo.library.p018ui.view.widget.matisse.internal.entity.Album;
import com.slzhibo.library.p018ui.view.widget.matisse.internal.entity.Item;
import com.slzhibo.library.p018ui.view.widget.matisse.internal.model.AlbumMediaCollection;
import com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.adapter.PreviewPagerAdapter;
import java.util.ArrayList;
import p067e.p304t.p305a.p316h.p328f.p352k.p402w.p406e.p407a.SelectionSpec;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.AlbumPreviewActivity */
/* loaded from: classes2.dex */
public class AlbumPreviewActivity extends BasePreviewActivity implements AlbumMediaCollection.AbstractC2921a {

    /* renamed from: q */
    public AlbumMediaCollection f8901q = new AlbumMediaCollection();

    /* renamed from: r */
    public boolean f8902r;

    @Override // com.slzhibo.library.p018ui.view.widget.matisse.internal.model.AlbumMediaCollection.AbstractC2921a
    /* renamed from: S */
    public void mo13760S() {
    }

    @Override // com.slzhibo.library.p018ui.view.widget.matisse.internal.model.AlbumMediaCollection.AbstractC2921a
    /* renamed from: a */
    public void mo13759a(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(Item.m13797a(cursor));
        }
        if (!arrayList.isEmpty()) {
            PreviewPagerAdapter previewPagerAdapter = (PreviewPagerAdapter) this.f8905d.getAdapter();
            previewPagerAdapter.m13743a(arrayList);
            previewPagerAdapter.notifyDataSetChanged();
            if (!this.f8902r) {
                this.f8902r = true;
                int indexOf = arrayList.indexOf((Item) getIntent().getParcelableExtra("extra_item"));
                this.f8905d.setCurrentItem(indexOf, false);
                this.f8911j = indexOf;
            }
        }
    }

    @Override // com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.BasePreviewActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.support.p001v4.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!SelectionSpec.m2024g().f19722q) {
            setResult(0);
            finish();
            return;
        }
        this.f8901q.m13774a(this, this);
        this.f8901q.m13772a((Album) getIntent().getParcelableExtra("extra_album"));
        Item item = (Item) getIntent().getParcelableExtra("extra_item");
        if (this.f8904c.f19711f) {
            this.f8907f.setCheckedNum(this.f8903b.m2016b(item));
        } else {
            this.f8907f.setChecked(this.f8903b.m2012d(item));
        }
        m13765b(item);
    }

    @Override // android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f8901q.m13775a();
    }
}
