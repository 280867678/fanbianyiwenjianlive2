package com.tomatolive.library.p400ui.view.widget.matisse.internal.p401ui;

import android.database.Cursor;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import com.tomatolive.library.p400ui.view.widget.matisse.internal.entity.Album;
import com.tomatolive.library.p400ui.view.widget.matisse.internal.entity.Item;
import com.tomatolive.library.p400ui.view.widget.matisse.internal.entity.SelectionSpec;
import com.tomatolive.library.p400ui.view.widget.matisse.internal.model.AlbumMediaCollection;
import com.tomatolive.library.p400ui.view.widget.matisse.internal.p401ui.adapter.PreviewPagerAdapter;
import java.util.ArrayList;

/* renamed from: com.tomatolive.library.ui.view.widget.matisse.internal.ui.AlbumPreviewActivity */
/* loaded from: classes5.dex */
public class AlbumPreviewActivity extends BasePreviewActivity implements AlbumMediaCollection.AlbumMediaCallbacks {
    public static final String EXTRA_ALBUM = "extra_album";
    public static final String EXTRA_ITEM = "extra_item";
    private AlbumMediaCollection mCollection = new AlbumMediaCollection();
    private boolean mIsAlreadySetPosition;

    @Override // com.tomatolive.library.p400ui.view.widget.matisse.internal.model.AlbumMediaCollection.AlbumMediaCallbacks
    public void onAlbumMediaReset() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tomatolive.library.p400ui.view.widget.matisse.internal.p401ui.BasePreviewActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        if (!SelectionSpec.getInstance().hasInited) {
            setResult(0);
            finish();
            return;
        }
        this.mCollection.onCreate(this, this);
        this.mCollection.load((Album) getIntent().getParcelableExtra("extra_album"));
        Item item = (Item) getIntent().getParcelableExtra("extra_item");
        if (this.mSpec.countable) {
            this.mCheckView.setCheckedNum(this.mSelectedCollection.checkedNumOf(item));
        } else {
            this.mCheckView.setChecked(this.mSelectedCollection.isSelected(item));
        }
        updateSize(item);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mCollection.onDestroy();
    }

    @Override // com.tomatolive.library.p400ui.view.widget.matisse.internal.model.AlbumMediaCollection.AlbumMediaCallbacks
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
                int indexOf = arrayList.indexOf((Item) getIntent().getParcelableExtra("extra_item"));
                this.mPager.setCurrentItem(indexOf, false);
                this.mPreviousPos = indexOf;
            }
        }
    }
}
