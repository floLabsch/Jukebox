PRAGMA foreign_keys = ON;

CREATE TABLE IF NOT EXISTS gast (
    gast_id INTEGER PRIMARY KEY AUTOINCREMENT,
    name    TEXT NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS musikwunsch (
    wunsch_id INTEGER PRIMARY KEY AUTOINCREMENT,
    bandname  TEXT NOT NULL COLLATE NOCASE,
    titelname TEXT NOT NULL COLLATE NOCASE,
    genre     TEXT NOT NULL,
    gast_id   INTEGER NOT NULL REFERENCES gast(gast_id),
    UNIQUE (bandname, titelname)
);

CREATE TABLE IF NOT EXISTS vote (
    vote_id   INTEGER PRIMARY KEY AUTOINCREMENT,
    gast_id   INTEGER NOT NULL REFERENCES gast(gast_id),
    wunsch_id INTEGER NOT NULL REFERENCES musikwunsch(wunsch_id),
    zeitpunkt TEXT NOT NULL DEFAULT CURRENT_TIMESTAMP
);