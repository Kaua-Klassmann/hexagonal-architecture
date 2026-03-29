use std::time::SystemTime;

pub(crate) struct Visit {
    id: String,
    date_time: SystemTime,
    resident_id: String,
    visitant_id: String,
}

impl Visit {
    pub(crate) fn new(
        id: String,
        date_time: SystemTime,
        resident_id: String,
        visitant_id: String,
    ) -> Self {
        Self {
            id,
            date_time,
            resident_id,
            visitant_id,
        }
    }
}
