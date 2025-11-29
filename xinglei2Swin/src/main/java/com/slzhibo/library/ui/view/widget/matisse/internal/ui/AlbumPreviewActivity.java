package com.slzhibo.library.ui.view.widget.matisse.internal.ui;

import android.database.Cursor;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Album;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.SelectionSpec;
import com.slzhibo.library.ui.view.widget.matisse.internal.model.AlbumMediaCollection;
import com.slzhibo.library.ui.view.widget.matisse.internal.model.AlbumMediaCollection.AlbumMediaCallbacks;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.PreviewPagerAdapter;
import java.util.ArrayList;
import java.util.List;

public class AlbumPreviewActivity extends BasePreviewActivity implements AlbumMediaCallbacks {
    public static final String EXTRA_ALBUM = "extra_album";
    public static final String EXTRA_ITEM = "extra_item";
    private AlbumMediaCollection mCollection = new AlbumMediaCollection();
    private boolean mIsAlreadySetPosition;

    public void onAlbumMediaReset() {
    }

    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (SelectionSpec.getInstance().hasInited == null) {
            setResult(null);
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

    protected void onDestroy() {
        super.onDestroy();
        this.mCollection.onDestroy();
    }

    public void onAlbumMediaLoad(Cursor cursor) {
        List arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(Item.valueOf(cursor));
        }
        if (arrayList.isEmpty() == null) {
            PreviewPagerAdapter previewPagerAdapter = (PreviewPagerAdapter) this.mPager.getAdapter();
            previewPagerAdapter.addAll(arrayList);
            previewPagerAdapter.notifyDataSetChanged();
            if (this.mIsAlreadySetPosition == null) {
                this.mIsAlreadySetPosition = true;
                cursor = arrayList.indexOf((Item) getIntent().getParcelableExtra("extra_item"));
                this.mPager.setCurrentItem(cursor, false);
                this.mPreviousPos = cursor;
            }
        }
    }
}
