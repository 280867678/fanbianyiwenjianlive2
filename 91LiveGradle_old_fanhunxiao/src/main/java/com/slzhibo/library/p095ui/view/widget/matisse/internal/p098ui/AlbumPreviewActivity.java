package com.slzhibo.library.p095ui.view.widget.matisse.internal.p098ui;

import android.database.Cursor;
import android.os.Bundle;
import android.support.annotation.Nullable;
import com.slzhibo.library.p095ui.view.widget.matisse.internal.entity.Album;
import com.slzhibo.library.p095ui.view.widget.matisse.internal.entity.Item;
import com.slzhibo.library.p095ui.view.widget.matisse.internal.entity.SelectionSpec;
import com.slzhibo.library.p095ui.view.widget.matisse.internal.model.AlbumMediaCollection;
import com.slzhibo.library.p095ui.view.widget.matisse.internal.p098ui.adapter.PreviewPagerAdapter;
import java.util.ArrayList;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.AlbumPreviewActivity */
public class AlbumPreviewActivity extends BasePreviewActivity implements AlbumMediaCollection.AlbumMediaCallbacks {
    private AlbumMediaCollection mCollection = new AlbumMediaCollection();
    private boolean mIsAlreadySetPosition;

    @Override // com.slzhibo.library.p095ui.view.widget.matisse.internal.model.AlbumMediaCollection.AlbumMediaCallbacks
    public void onAlbumMediaReset() {
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.p095ui.view.widget.matisse.internal.p098ui.BasePreviewActivity, android.support.p002v4.app.ComponentActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!SelectionSpec.getInstance().hasInited) {
            setResult(0);
            finish();
            return;
        }
        this.mCollection.onCreate(this, this);
        this.mCollection.load((Album) getIntent().getParcelableExtra("extra_album"));
        Item item = (Item) getIntent().getParcelableExtra(com.gen.p060mh.webapp_extensions.matisse.internal.p061ui.AlbumPreviewActivity.EXTRA_ITEM);
        if (this.mSpec.countable) {
            this.mCheckView.setCheckedNum(this.mSelectedCollection.checkedNumOf(item));
        } else {
            this.mCheckView.setChecked(this.mSelectedCollection.isSelected(item));
        }
        updateSize(item);
    }

    /* access modifiers changed from: protected */
    @Override // android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onDestroy() {
        super.onDestroy();
        this.mCollection.onDestroy();
    }

    @Override // com.slzhibo.library.p095ui.view.widget.matisse.internal.model.AlbumMediaCollection.AlbumMediaCallbacks
    public void onAlbumMediaLoad(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(Item.valueOf(cursor));
        }
        if (!arrayList.isEmpty()) {
            PreviewPagerAdapter previewPagerAdapter = (PreviewPagerAdapter) this.mPager.getAdapter();
            previewPagerAdapter.addAll(arrayList);
            previewPagerAdapter.notifyDataSetChanged();
            if (!this.mIsAlreadySetPosition) {
                this.mIsAlreadySetPosition = true;
                int indexOf = arrayList.indexOf((Item) getIntent().getParcelableExtra(com.gen.p060mh.webapp_extensions.matisse.internal.p061ui.AlbumPreviewActivity.EXTRA_ITEM));
                this.mPager.setCurrentItem(indexOf, false);
                this.mPreviousPos = indexOf;
            }
        }
    }
}
