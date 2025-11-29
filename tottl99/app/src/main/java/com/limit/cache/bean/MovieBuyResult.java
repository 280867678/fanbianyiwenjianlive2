package com.limit.cache.bean;

/* loaded from: classes.dex */
public final class MovieBuyResult {
    private final int movie_code;

    public MovieBuyResult(int i) {
        this.movie_code = i;
    }

    public static /* synthetic */ MovieBuyResult copy$default(MovieBuyResult movieBuyResult, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = movieBuyResult.movie_code;
        }
        return movieBuyResult.copy(i);
    }

    public final int component1() {
        return this.movie_code;
    }

    public final MovieBuyResult copy(int i) {
        return new MovieBuyResult(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MovieBuyResult) && this.movie_code == ((MovieBuyResult) obj).movie_code;
    }

    public final int getMovie_code() {
        return this.movie_code;
    }

    public int hashCode() {
        return this.movie_code;
    }

    public String toString() {
        return "MovieBuyResult(movie_code=" + this.movie_code + ')';
    }
}
