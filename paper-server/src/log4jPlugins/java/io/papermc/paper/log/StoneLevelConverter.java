package io.papermc.paper.log;

import org.apache.logging.log4j.core.LogEvent;
import org.apache.logging.log4j.core.config.plugins.Plugin;
import org.apache.logging.log4j.core.pattern.ConverterKeys;
import org.apache.logging.log4j.core.pattern.LogEventPatternConverter;
import org.apache.logging.log4j.core.pattern.PatternConverter;

@Plugin(
    name = "StoneLevelConverter",
    category = PatternConverter.CATEGORY
)
@ConverterKeys({"stoneLevel"})
public final class StoneLevelConverter extends LogEventPatternConverter {

    private StoneLevelConverter() {
        super("StoneLevel", "stoneLevel");
    }

    public static StoneLevelConverter newInstance(String[] options) {
        return new StoneLevelConverter();
    }

    @Override
    public void format(LogEvent event, StringBuilder output) {
        String level = event.getLevel().name();

        output.append(switch (level) {
            case "TRACE" -> "İZLEME";
            case "DEBUG" -> "AYIKLAMA";
            case "INFO" -> "BİLGİ";
            case "WARN" -> "UYARI";
            case "ERROR" -> "HATA";
            case "FATAL" -> "KRİTİK";
            default -> level;
        });
    }
}
