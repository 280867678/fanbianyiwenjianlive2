package com.hex.wanshiwu.v2.nidongde.engine.sebo;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.engine.sebo.model.detail.SeBoDetailResponse;
import com.hex.wanshiwu.v2.nidongde.engine.sebo.model.home.Movie;
import com.hex.wanshiwu.v2.nidongde.engine.sebo.model.home.SeBoCollectionResponse;
import com.hex.wanshiwu.v2.nidongde.engine.sebo.model.search.Row;
import com.hex.wanshiwu.v2.nidongde.engine.sebo.model.search.SeBoSearchResponse;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.sebo.SeBoParser */
/* loaded from: classes2.dex */
public class SeBoParser implements IVideoParser {

    /* renamed from: a */
    public String f29664a = SeBoService.class.getName();

    /* renamed from: b */
    public Gson f29665b = new Gson();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        SeBoDetailResponse seBoDetailResponse = (SeBoDetailResponse) this.f29665b.m15432a(str2, (Class<Object>) SeBoDetailResponse.class);
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.f29664a);
        video.m31573c(String.valueOf(seBoDetailResponse.getData().getId()));
        video.m31571e(seBoDetailResponse.getData().getName());
        video.m31570f(seBoDetailResponse.getData().getNetworkUrl());
        videoDetails.m31568a(video);
        videoDetails.m31566a(true);
        return videoDetails;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome home(Retrofit retrofit, String str, String str2) {
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (Movie movie : ((SeBoCollectionResponse) this.f29665b.m15432a(str2, (Class<Object>) SeBoCollectionResponse.class)).getData().getMovies()) {
            Video video = new Video();
            video.m31572d(this.f29664a);
            video.m31573c(String.valueOf(movie.getId()));
            video.m31571e(movie.getMovieName());
            video.m31576a(movie.getMoviePhoto());
            video.m31574b("");
            video.m31570f(movie.getNetworkUrl());
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome search(Retrofit retrofit, String str, String str2) {
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (Row row : ((SeBoSearchResponse) this.f29665b.m15432a(str2, (Class<Object>) SeBoSearchResponse.class)).getData().getRows()) {
            Video video = new Video();
            video.m31572d(this.f29664a);
            video.m31573c(String.valueOf(row.getId()));
            video.m31571e(row.getMovieName());
            video.m31576a(row.getMoviePhoto());
            video.m31574b("");
            video.m31570f("");
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
