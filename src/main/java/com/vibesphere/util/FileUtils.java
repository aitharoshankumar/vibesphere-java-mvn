package com.vibesphere.util;

import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

public class FileUtils {
    public static String detectMediaType(MultipartFile file){
        if (file == null) return null;
        String content = file.getContentType();
        if(content == null) return null;
        if(content.startsWith("image/")) return "image";
        if(content.startsWith("video/")) return "video";
        return "file";
    }

    public static long sizeOf(MultipartFile mf){ return mf == null ? 0 : mf.getSize(); }
}
