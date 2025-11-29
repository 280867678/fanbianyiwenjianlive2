package com.seven.movie.commonres.value;

import com.seven.movie.StringFog;

/* loaded from: classes10.dex */
public class HValues extends Values {
    public String searchInputTips = StringFog.decrypt("vMbggePlxLGL17yDrtjqlpyA0P/7y6K+s9/Dgu7WxK2m16O5");

    @Override // com.seven.movie.commonres.value.Values
    public String getSearchInputTips() {
        return this.searchInputTips;
    }

    @Override // com.seven.movie.commonres.value.Values
    public String getMovieCachePath() {
        return StringFog.decrypt("HDQkIAk3TUhOU1c=");
    }

    @Override // com.seven.movie.commonres.value.Values
    public String getBrandChannel() {
        return StringFog.decrypt("PBQE");
    }
}
