package com.okdl.movie.download.api;

import com.okdl.movie.download.data.FFConcat;

/* loaded from: classes8.dex */
public interface FFConcatListener {
    public static final int ADD_FFCONCAT_DATA_DLOAD_ERROR = 3;
    public static final int ADD_FFCONCAT_DATA_EMPTY = 1;
    public static final int ADD_FFCONCAT_DATA_REPEAT = 2;
    public static final int ADD_FFCONCAT_DATA_SUCCESS = 0;

    /* loaded from: classes.dex */
    public @interface AddState {
    }

    void onCreateFFconcatFail(FFConcat fFConcat, @AddState int i);

    void onCreateFFconcatSuccess(FFConcat fFConcat);
}
