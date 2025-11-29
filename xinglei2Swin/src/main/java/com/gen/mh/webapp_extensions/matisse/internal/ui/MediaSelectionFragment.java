package com.gen.mh.webapp_extensions.matisse.internal.ui;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.matisse.internal.entity.Album;
import com.gen.mh.webapp_extensions.matisse.internal.entity.Item;
import com.gen.mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.mh.webapp_extensions.matisse.internal.model.AlbumMediaCollection;
import com.gen.mh.webapp_extensions.matisse.internal.model.AlbumMediaCollection$AlbumMediaCallbacks;
import com.gen.mh.webapp_extensions.matisse.internal.ui.adapter.AlbumMediaAdapter;
import com.gen.mh.webapp_extensions.matisse.internal.ui.adapter.AlbumMediaAdapter$CheckStateListener;
import com.gen.mh.webapp_extensions.matisse.internal.ui.adapter.AlbumMediaAdapter$OnMediaClickListener;
import com.gen.mh.webapp_extensions.matisse.internal.ui.widget.MediaGridInset;
import com.gen.mh.webapp_extensions.matisse.internal.utils.UIUtils;

public class MediaSelectionFragment extends Fragment implements AlbumMediaCollection$AlbumMediaCallbacks, AlbumMediaAdapter$CheckStateListener, AlbumMediaAdapter$OnMediaClickListener {
    public static final String EXTRA_ALBUM = "extra_album";
    private AlbumMediaAdapter mAdapter;
    private final AlbumMediaCollection mAlbumMediaCollection = new AlbumMediaCollection();
    private AlbumMediaAdapter$CheckStateListener mCheckStateListener;
    private AlbumMediaAdapter$OnMediaClickListener mOnMediaClickListener;
    private RecyclerView mRecyclerView;
    private MediaSelectionFragment$SelectionProvider mSelectionProvider;

    public static MediaSelectionFragment newInstance(Album album) {
        Fragment mediaSelectionFragment = new MediaSelectionFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("extra_album", album);
        mediaSelectionFragment.setArguments(bundle);
        return mediaSelectionFragment;
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof MediaSelectionFragment$SelectionProvider) {
            this.mSelectionProvider = (MediaSelectionFragment$SelectionProvider) context;
            if (context instanceof AlbumMediaAdapter$CheckStateListener) {
                this.mCheckStateListener = (AlbumMediaAdapter$CheckStateListener) context;
            }
            if (context instanceof AlbumMediaAdapter$OnMediaClickListener) {
                this.mOnMediaClickListener = (AlbumMediaAdapter$OnMediaClickListener) context;
                return;
            }
            return;
        }
        throw new IllegalStateException("Context must implement SelectionProvider.");
    }

    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_web_sdk_media_selection, viewGroup, false);
    }

    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.recyclerview);
    }

    public void onActivityCreated(@Nullable Bundle bundle) {
        int spanCount;
        super.onActivityCreated(bundle);
        Album album = (Album) getArguments().getParcelable("extra_album");
        this.mAdapter = new AlbumMediaAdapter(getContext(), this.mSelectionProvider.provideSelectedItemCollection(), this.mRecyclerView);
        this.mAdapter.registerCheckStateListener(this);
        this.mAdapter.registerOnMediaClickListener(this);
        this.mRecyclerView.setHasFixedSize(true);
        SelectionSpec instance = SelectionSpec.getInstance();
        if (instance.gridExpectedSize > 0) {
            spanCount = UIUtils.spanCount(getContext(), instance.gridExpectedSize);
        } else {
            spanCount = instance.spanCount;
        }
        this.mRecyclerView.setLayoutManager(new GridLayoutManager(getContext(), spanCount));
        this.mRecyclerView.addItemDecoration(new MediaGridInset(spanCount, getResources().getDimensionPixelSize(R.dimen.media_grid_spacing), false));
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAlbumMediaCollection.onCreate(getActivity(), this);
        this.mAlbumMediaCollection.load(album, instance.capture);
        this.mRecyclerView.addOnScrollListener(new OnScrollListener() {
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (i != 0) {
                    MediaSelectionFragment.this.mAdapter.stop();
                } else if (MediaSelectionFragment.this.mRecyclerView.canScrollVertically(-1) == null) {
                    MediaSelectionFragment.this.mAdapter.start();
                }
            }
        });
    }

    public void onResume() {
        super.onResume();
        this.mAdapter.start();
    }

    public void onPause() {
        this.mAdapter.stop();
        super.onPause();
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.mAlbumMediaCollection.onDestroy();
    }

    public void refreshMediaGrid() {
        this.mAdapter.notifyDataSetChanged();
    }

    public void refreshSelection() {
        this.mAdapter.refreshSelection();
    }

    public void onAlbumMediaLoad(Cursor cursor) {
        this.mAdapter.swapCursor(cursor);
    }

    public void onAlbumMediaReset() {
        this.mAdapter.swapCursor(null);
    }

    public void onUpdate() {
        AlbumMediaAdapter$CheckStateListener albumMediaAdapter$CheckStateListener = this.mCheckStateListener;
        if (albumMediaAdapter$CheckStateListener != null) {
            albumMediaAdapter$CheckStateListener.onUpdate();
        }
    }

    public void onMediaClick(Album album, Item item, int i) {
        album = this.mOnMediaClickListener;
        if (album != null) {
            album.onMediaClick((Album) getArguments().getParcelable("extra_album"), item, i);
        }
    }
}
