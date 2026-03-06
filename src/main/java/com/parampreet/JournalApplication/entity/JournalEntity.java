package com.parampreet.JournalApplication.entity;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "journal_entries")
@Getter
@Setter
@Data
public class JournalEntity
{
    @Id
    @JsonSerialize(using = ToStringSerializer.class)
    public ObjectId id;
    public String title;
    public String content;


}
