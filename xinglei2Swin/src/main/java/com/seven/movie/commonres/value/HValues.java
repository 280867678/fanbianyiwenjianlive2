package com.seven.movie.commonres.value;

import com.seven.movie.StringFog;

public class HValues extends Values {
    public String searchInputTips = StringFog.decrypt("vMbggePlxLGL17yDrtjqlpyA0P/7y6K+s9/Dgu7WxK2m16O5");

    public String getSearchInputTips() {
        return this.searchInputTips;
    }

    public String getMovieCachePath() {
        return StringFog.decrypt("HDQkIAk3TUhOU1c=");
    }

    public String getBrandChannel() {
        return StringFog.decrypt("PBQE");
    }
}
