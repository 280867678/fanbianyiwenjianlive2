package com.okdl.movie.download.api;

import com.okdl.movie.download.data.FFConcat;

public interface FFConcatListener {
    public static final int ADD_FFCONCAT_DATA_DLOAD_ERROR = 3;
    public static final int ADD_FFCONCAT_DATA_EMPTY = 1;
    public static final int ADD_FFCONCAT_DATA_REPEAT = 2;
    public static final int ADD_FFCONCAT_DATA_SUCCESS = 0;

    void onCreateFFconcatFail(FFConcat fFConcat, @FFConcatListener$AddState int i);

    void onCreateFFconcatSuccess(FFConcat fFConcat);
}
